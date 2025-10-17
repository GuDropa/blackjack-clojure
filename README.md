# 🃏 Clojure Blackjack

A simple command-line **Blackjack** game written in **Clojure**, featuring **one player vs. the dealer**.

---

## 🎮 Game Rules

- The goal is to get as close to **21** as possible without going over.  
- Number cards count as their value, face cards as **10**, and **Aces** can be **1** or **11**.  
- You start with **two cards**; so does the dealer (one hidden).  
- On your turn, you can:
  - **Hit** → draw another card  
  - **Stand** → keep your total and end your turn  
- The dealer draws until reaching **17** or higher.  
- Whoever is closest to 21 without busting wins.

---

## ⚙️ Installation & Running

### 1. Prerequisites
Make sure you have **Clojure** installed.  

If not, install it via:
```bash
brew install clojure      # macOS
sudo apt install clojure  # Linux (Debian/Ubuntu)
```

### 2. Clone the Repository
```bash
git clone https://github.com/yourusername/clojure-blackjack.git
cd clojure-blackjack
```

### 3. Run the game
If using the Clojure CLI tools:
```bash
clj -M -m blackjack.core
```

If using Leiningen
```bash
lein run
```

### 4. 🧠 Example Output
```bash
Your hand: [K♠, 7♥] (Total: 17)
Dealer shows: [9♦, ?]

Hit or stand? > hit
You drew: 3♣
Your total is now 20.
Hit or stand? > stand
Dealer's hand: [9♦, 7♣] (Total: 16)
Dealer draws: 5♥
Dealer busts! You win 🎉
```
