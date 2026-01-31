const chat = document.getElementById("chatArea");
const input = document.getElementById("userInput");

const API_BASE = "http://localhost:8080/api/ai-leads";

let step = 0;
let lead = {};

/* ---------- UI HELPERS ---------- */

function bot(text) {
  const div = document.createElement("div");
  div.className = "bot";
  div.innerText = text;
  chat.appendChild(div);
  chat.scrollTo({ top: chat.scrollHeight, behavior: "smooth" });
}

function user(text) {
  const div = document.createElement("div");
  div.className = "user";
  div.innerText = text;
  chat.appendChild(div);
  chat.scrollTo({ top: chat.scrollHeight, behavior: "smooth" });
}

function renderOptions(options, cb) {
  const wrap = document.createElement("div");
  wrap.className = "bot";

  options.forEach((o) => {
    const btn = document.createElement("button");
    btn.className = "option-btn";
    btn.innerText = o.label;
    btn.onclick = () => {
      user(o.label);
      cb(o.value);
    };
    wrap.appendChild(btn);
  });

  chat.appendChild(wrap);
  chat.scrollTo({ top: chat.scrollHeight, behavior: "smooth" });
}

/* ---------- MAIN INPUT ---------- */

function send() {
  const value = input.value.trim();
  if (!value) return;

  user(value);
  input.value = "";

  if (step === "QUESTION") {
    bot("Thanks for your question. Our team will follow up if needed.");
    showNext();
    return;
  }

  if (step === "END") {
    handleNext(value);
    return;
  }

  switch (step) {
    case 0:
      lead.name = value;
      bot(`Nice to meet you, ${lead.name}. What’s your email address?`);
      step = 1;
      break;

    case 1:
      if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(value)) {
        bot("Please enter a valid email.");
        return;
      }
      lead.email = value;
      bot("Please enter your 10-digit mobile number.");
      step = 2;
      break;

    case 2:
      if (!/^[6-9]\d{9}$/.test(value)) {
        bot("Please enter a valid Indian mobile number.");
        return;
      }
      lead.phone = value;

      // 🔗 BACKEND CHECK
      fetch(`${API_BASE}/check`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          email: lead.email,
          phone: lead.phone,
        }),
      })
        .then((res) => res.json())
        .then((existing) => {
          if (existing && existing.id) {
            lead = existing;

            bot(
              `Welcome back ${existing.name} 👋\n` +
                `Last time you explored ${existing.interestedProgram}.\n` +
                `Would you like to continue or explore something else?`,
            );

            renderOptions(
              [
                { label: "Continue same program", value: "continue" },
                { label: "Explore other programs", value: "explore" },
              ],
              handleReturningUser,
            );

            step = "RETURNING";
          } else {
            askProgram();
          }
        })
        .catch(() => {
          bot("Unable to verify profile. Please continue.");
          askProgram();
        });

      break;
  }
}

/* ---------- RETURNING USER ---------- */

function handleReturningUser(choice) {
  if (choice === "continue") {
    // Ensure required fields exist
    lead.interestedProgram = lead.interestedProgram || "Leadership Essentials";
    askUrgency(); // resume flow properly
  } else {
    askProgram();
  }
}

/* ---------- PROGRAM ---------- */

function askProgram() {
  bot("Which program are you interested in?");
  renderOptions(
    [
      { label: "Leadership Essentials", value: "Leadership Essentials" },
      {
        label: "100 Board Members Program",
        value: "100 Board Members Program",
      },
      {
        label: "Master of Business Warfare",
        value: "Master of Business Warfare",
      },
      { label: "Just exploring", value: "Exploring" },
    ],
    selectProgram,
  );
  step = "PROGRAM";
}

function selectProgram(value) {
  lead.interestedProgram = value;
  askUrgency();
}

/* ---------- URGENCY ---------- */

function askUrgency() {
  bot("How soon are you looking to take action?");
  renderOptions(
    [
      { label: "Immediate", value: "Immediate" },
      { label: "1–3 Months", value: "1-3 Months" },
      { label: "Just Exploring", value: "Just Exploring" },
    ],
    selectUrgency,
  );
  step = "URGENCY"; // 🔥 REQUIRED
}

function selectUrgency(value) {
  lead.urgency = value;
  askCareerStage();
}

/* ---------- CAREER STAGE ---------- */

function askCareerStage() {
  bot("Which best describes your current career stage?");
  renderOptions(
    [
      { label: "Student / Early Career", value: "Student" },
      { label: "Mid-level Professional", value: "Mid-level" },
      { label: "Senior Leader", value: "Senior" },
      { label: "CXO / Founder", value: "CXO" },
    ],
    selectCareerStage,
  );
  step = "CAREER";
}

function selectCareerStage(value) {
  lead.careerStage = value;
  saveLead();
}

/* ---------- SAVE TO BACKEND ---------- */

function saveLead() {
  fetch(API_BASE, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(lead),
  })
    .then((res) => res.json())
    .then((saved) => {
      lead = saved;

      bot(
        `Assessment Complete ✅\n\n` +
          `Intent Level: ${saved.intentLevel}\n` +
          `Recommended Action: ${saved.nextAction}\n\n` +
          `${saved.aiRecommendation}`,
      );

      showNext();
    })
    .catch(() => {
      bot("Something went wrong while saving your details.");
      showNext();
    });
}

/* ---------- POST FLOW ---------- */

function showNext() {
  bot("What would you like to do next?");
  renderOptions(
    [
      { label: "Explore programs", value: "explore" },
      { label: "Talk to a counsellor", value: "counsellor" },
      { label: "Ask a question", value: "question" },
      { label: "Restart advisor", value: "restart" },
    ],
    handleNext,
  );
  step = "END";
}

function handleNext(action) {
  const val = action.toLowerCase();

  if (val === "restart") {
    resetChat();
  } else if (val === "counsellor") {
    bot("A senior counsellor will contact you shortly.");
    showNext();
  } else if (val === "explore") {
    askProgram();
  } else if (val === "question") {
    bot("Sure. Please type your question.");
    step = "QUESTION";
  }
}

/* ---------- RESET ---------- */

function resetChat() {
  chat.innerHTML = "";
  lead = {};
  step = 0;
  bot("Welcome to Iron Lady. I’ll help you find the right leadership path.");
  bot("To begin, what is your full name?");
}

/* ---------- INIT ---------- */

bot("Welcome to Iron Lady. I’ll help you find the right leadership path.");
bot("To begin, what is your full name?");
input.addEventListener("keypress", (e) => e.key === "Enter" && send());
