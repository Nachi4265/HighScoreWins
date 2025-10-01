package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


       Scanner scanner = new Scanner(System.in);

       //Get Team names and Scores from User: Team1:Team2|00:00
        System.out.println("Please enter Team names and Scores as follows:   Team1:Team2|00:00   ");
        String input = scanner.nextLine();

        //Separate teams names from scores
        String[]namesAndScoresSplit = input.split("\\|");
        String names = namesAndScoresSplit[0];
        String scores = namesAndScoresSplit[1];

        //Display Team names and Scores.
        System.out.println(names);
        System.out.println(scores);

        //Split Team Names into two parts
        String[]namesSplit = names.split(":");
        String team1 = namesSplit[0];
        String team2 = namesSplit[1];

        //Split Team Scores into two parts
        String[]scoresSplit = scores.split(":");
        //String score1 = scoresSplit[0];
        //String score2 = scoresSplit[1];

        //Turn the string scores into int
        int score1 = Integer.parseInt(scoresSplit[0]);
        int score2 = Integer.parseInt(scoresSplit[1]);

        if (score1Parse>score2Parse){
            System.out.println(team1 + " is the winner");
        }else if(score1Parse<score2Parse) {
            System.out.println(team2 + " is the winner");
        } else {
            System.out.println("It's a tie!");
        }

    }
}