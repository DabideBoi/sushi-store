package com.sushigame.model;

/**
 * Represents the different states the game can be in.
 * Simple enum to track what screen we're on.
 */
public enum GameState {
    ORDERING,    // Customer is ordering, we're on the ordering screen
    PREPARING,   // We're making sushi on the preparation screen
    RESTOCKING,  // We're buying more ingredients on the restock screen
    GAME_OVER    // Game has ended
}
