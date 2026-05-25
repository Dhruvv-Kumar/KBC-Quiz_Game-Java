package kbc;

import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class QuizScreen extends Frame implements ActionListener {

    String playerName;

    Label question, timerLabel, lifelineTitle;
    Label pollA, pollB, pollC, pollD, expertLabel;

    Button opA, opB, opC, opD;
    Button lockBtn, lifeline5050, lifelinePoll, lifelineExpert;

    Label prizeLabels[];

    int currentQ = 0;
    int score = 0;

    boolean optionSelected = false;
    boolean locked = false;
    boolean gameOver = false;

    boolean used5050 = false;
    boolean usedPoll = false;
    boolean usedExpert = false;

    int selectedOption = -1;

    String questions[] = {
        "Which is the largest planet in our Solar System?",
        "Who is known as the Father of the Indian Constitution?",
        "Which gas is most abundant in Earth's atmosphere?",
        "What is the national animal of India?",
        "Which continent is known as the Dark Continent?"
    };

    String options[][] = {
        {"Earth", "Jupiter", "Mars", "Saturn"},
        {"Mahatma Gandhi", "Jawaharlal Nehru", "B. R. Ambedkar", "Rajendra Prasad"},
        {"Oxygen", "Carbon Dioxide", "Nitrogen", "Hydrogen"},
        {"Tiger", "Lion", "Elephant", "Leopard"},
        {"Asia", "Africa", "Australia", "South America"}
    };

    int answers[] = {1, 2, 2, 0, 1};
    int prizeMoney[] = {1000, 5000, 10000, 50000, 100000};

    TimerThread timer;

    // ===== CONSTRUCTOR (VERY IMPORTANT) =====
    public QuizScreen(String name) {

        this.playerName = name;

        setTitle("KBC Quiz");
        setSize(950, 600);
        setLayout(null);
        setResizable(false);
        setBackground(new Color(48, 25, 52));

        timerLabel = new Label("Time: 30");
        timerLabel.setBounds(750, 40, 120, 30);
        timerLabel.setForeground(Color.YELLOW);
        add(timerLabel);

        question = new Label();
        question.setBounds(50, 90, 650, 40);
        question.setForeground(Color.WHITE);
        add(question);

        opA = createOption(50, 160);
        opB = createOption(370, 160);
        opC = createOption(50, 230);
        opD = createOption(370, 230);

        add(opA); add(opB); add(opC); add(opD);

        lockBtn = new Button("LOCK");
        lockBtn.setBounds(250, 300, 120, 40);
        lockBtn.addActionListener(this);
        add(lockBtn);

        lifelineTitle = new Label("LIFELINES");
        lifelineTitle.setBounds(50, 360, 120, 25);
        lifelineTitle.setForeground(Color.WHITE);
        add(lifelineTitle);

        lifeline5050 = new Button("50-50");
        lifeline5050.setBounds(50, 395, 80, 30);
        lifeline5050.addActionListener(this);
        add(lifeline5050);

        lifelinePoll = new Button("AUDIENCE");
        lifelinePoll.setBounds(140, 395, 80, 30);
        lifelinePoll.addActionListener(this);
        add(lifelinePoll);

        lifelineExpert = new Button("EXPERT");
        lifelineExpert.setBounds(230, 395, 80, 30);
        lifelineExpert.addActionListener(this);
        add(lifelineExpert);

        pollA = createPollLabel(50, 435);
        pollB = createPollLabel(50, 460);
        pollC = createPollLabel(50, 485);
        pollD = createPollLabel(50, 510);

        add(pollA); add(pollB); add(pollC); add(pollD);

        expertLabel = new Label("");
        expertLabel.setBounds(250, 450, 400, 30);
        expertLabel.setForeground(Color.YELLOW);
        add(expertLabel);

        prizeLabels = new Label[5];
        int y = 120;
        for (int i = prizeMoney.length - 1; i >= 0; i--) {
            prizeLabels[i] = new Label("Rs " + prizeMoney[i]);
            prizeLabels[i].setBounds(750, y, 150, 30);
            prizeLabels[i].setForeground(Color.WHITE);
            add(prizeLabels[i]);
            y += 40;
        }

        loadQuestion();
        highlightPrize();

        setVisible(true);

        timer = new TimerThread(timerLabel, this);
        timer.start();
    }

    // ===== UI HELPERS =====

    Button createOption(int x, int y) {
        Button b = new Button();
        b.setBounds(x, y, 300, 40);
        b.setBackground(Color.ORANGE);
        b.addActionListener(this);
        return b;
    }

    Label createPollLabel(int x, int y) {
        Label l = new Label("");
        l.setBounds(x, y, 200, 20);
        l.setForeground(Color.LIGHT_GRAY);
        return l;
    }

    void loadQuestion() {
        question.setText("Q" + (currentQ + 1) + ": " + questions[currentQ]);

        opA.setLabel(options[currentQ][0]);
        opB.setLabel(options[currentQ][1]);
        opC.setLabel(options[currentQ][2]);
        opD.setLabel(options[currentQ][3]);

        resetOptions();

        optionSelected = false;
        locked = false;
        selectedOption = -1;

        pollA.setText("");
        pollB.setText("");
        pollC.setText("");
        pollD.setText("");
        expertLabel.setText("");

        lockBtn.setLabel("LOCK");
    }

    void resetOptions() {
        Button[] btns = {opA, opB, opC, opD};
        for (Button b : btns) {
            b.setEnabled(true);
            b.setBackground(Color.ORANGE);
        }
    }

    void highlightPrize() {
        for (Label l : prizeLabels)
            l.setBackground(new Color(48, 25, 52));
        prizeLabels[currentQ].setBackground(Color.BLUE);
    }

    // ===== EVENTS =====

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == lifeline5050 && !used5050 && !locked) {
            apply5050();
            used5050 = true;
            lifeline5050.setEnabled(false);
            return;
        }

        if (e.getSource() == lifelinePoll && !usedPoll && !locked) {
            showAudiencePoll();
            usedPoll = true;
            lifelinePoll.setEnabled(false);
            return;
        }

        if (e.getSource() == lifelineExpert && !usedExpert && !locked) {
            expertLabel.setText(
                "Expert says: " + options[currentQ][answers[currentQ]]
            );
            usedExpert = true;
            lifelineExpert.setEnabled(false);
            return;
        }

        if (e.getSource() == lockBtn) {

            if (!optionSelected) return;

            if (!locked) {
                locked = true;
                if (selectedOption == answers[currentQ]) {
                    getButton(selectedOption).setBackground(Color.GREEN);
                    score = prizeMoney[currentQ];
                    lockBtn.setLabel("NEXT");
                } else {
                    getButton(selectedOption).setBackground(Color.RED);
                    showCorrectAnswer();
                    endGame();
                }
                return;
            }

            currentQ++;
            if (currentQ < questions.length) {
                loadQuestion();
                highlightPrize();
                timer.reset();
            } else {
                endGame();
            }
            return;
        }

        if (locked) return;

        resetOptions();
        Button b = (Button) e.getSource();
        b.setBackground(Color.CYAN);
        optionSelected = true;

        if (b == opA) selectedOption = 0;
        if (b == opB) selectedOption = 1;
        if (b == opC) selectedOption = 2;
        if (b == opD) selectedOption = 3;
    }

    // ===== LOGIC =====

    void apply5050() {
        Random r = new Random();
        int removed = 0;
        while (removed < 2) {
            int x = r.nextInt(4);
            if (x != answers[currentQ] && getButton(x).isEnabled()) {
                getButton(x).setEnabled(false);
                removed++;
            }
        }
    }

    void showAudiencePoll() {
        int[] poll = {10, 15, 20, 55};
        poll[answers[currentQ]] = 55;

        pollA.setText("A : " + poll[0] + "%");
        pollB.setText("B : " + poll[1] + "%");
        pollC.setText("C : " + poll[2] + "%");
        pollD.setText("D : " + poll[3] + "%");
    }

    Button getButton(int i) {
        if (i == 0) return opA;
        if (i == 1) return opB;
        if (i == 2) return opC;
        return opD;
    }

    void showCorrectAnswer() {
        getButton(answers[currentQ]).setBackground(Color.GREEN);
    }

    public void timeUp() {
        if (locked || gameOver) return;
        showCorrectAnswer();
        endGame();
    }

    void endGame() {
        gameOver = true;
        timer.stopTimer();
        dispose();
        new ResultScreen(playerName, score);
    }
}