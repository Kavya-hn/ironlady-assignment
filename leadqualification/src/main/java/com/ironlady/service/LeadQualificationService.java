package com.ironlady.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.ironlady.entity.QualifiedLead;

@Service
public class LeadQualificationService {

    private final Random random = new Random();

    private String pickRandom(List<String> messages) {
        return messages.get(random.nextInt(messages.size()));
    }

    public void applyAiLogic(QualifiedLead lead) {

        int score = 0;

        if ("CXO".equalsIgnoreCase(lead.getCareerStage())) score += 40;
        else if ("Senior".equalsIgnoreCase(lead.getCareerStage())) score += 30;
        else if ("Mid-level".equalsIgnoreCase(lead.getCareerStage())) score += 20;

        if ("Immediate".equalsIgnoreCase(lead.getUrgency())) score += 40;
        else if ("1-3 Months".equalsIgnoreCase(lead.getUrgency())) score += 20;

        if ("100 Board Members Program".equalsIgnoreCase(lead.getInterestedProgram())) {
            score += 20;
        }

        List<String> highIntentMessages = List.of(
            "You show strong leadership intent. Based on your profile, an immediate counsellor call will add maximum value.",
            "Your responses indicate high readiness. A direct conversation with our senior advisor is recommended.",
            "You appear well-aligned with this program. Let’s fast-track your journey with a one-on-one call."
        );

        List<String> mediumIntentMessages = List.of(
            "You’re a good fit for this program. A detailed walkthrough will help you decide confidently.",
            "Your interest is promising. We recommend a follow-up discussion to explore alignment.",
            "With some clarification, this program could be a strong match for you."
        );

        List<String> lowIntentMessages = List.of(
            "You’re in an early exploration phase. We’ll share insights to help you reflect.",
            "This is a good time to learn and observe. No pressure—explore at your pace.",
            "Leadership journeys start with curiosity. We’ll support you with curated resources."
        );

        lead.setIntentScore(score);

        if (score >= 70) {
            lead.setIntentLevel("HIGH");
            lead.setNextAction("CALL");
            lead.setAiRecommendation(pickRandom(highIntentMessages));
        } else if (score >= 40) {
            lead.setIntentLevel("MEDIUM");
            lead.setNextAction("FOLLOW_UP");
            lead.setAiRecommendation(pickRandom(mediumIntentMessages));
        } else {
            lead.setIntentLevel("LOW");
            lead.setNextAction("NURTURE");
            lead.setAiRecommendation(pickRandom(lowIntentMessages));
        }

        lead.setCreatedAt(LocalDateTime.now());
    }
}
