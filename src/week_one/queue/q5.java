package week_one.queue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Queue;

//큐를 이용해 카드 게임(앞의 카드를 버리고 다음 카드를 뒤로 보내기)을 시뮬레이션하라.
import java.util.*;

public class q5 {
    private ArrayList<Integer> cards = new ArrayList<>();
    private Queue<Integer> player1 = new LinkedList<>();
    private Queue<Integer> player2 = new LinkedList<>();

    q5() {
        mixCard();
        distributeCard();
        startGame();
    }

    private void mixCard() {
        for (int i = 1; i <= 13; i++) {
            for (int j = 0; j < 4; j++) {
                cards.add(i);
            }
        }
        Collections.shuffle(cards);
    }

    private void distributeCard() {
        int mid = cards.size() / 2;
        for (int i = 0; i < mid; i++) player1.add(cards.get(i));
        for (int i = mid; i < cards.size(); i++) player2.add(cards.get(i));
    }

    private void startGame() {
        while (!player1.isEmpty() && !player2.isEmpty()) {
            Integer p1Card = player1.poll();
            Integer p2Card = player2.poll();

            if (p1Card > p2Card) {
                player1.add(p1Card);
                player1.add(p2Card);
            } else if (p1Card < p2Card) {
                player2.add(p1Card);
                player2.add(p2Card);
            } else {
                // 무승부 처리: 양 카드 버림
            }
        }

        if (player1.isEmpty()) System.out.println("Player 2 승리!");
        else System.out.println("Player 1 승리!");
    }

}

