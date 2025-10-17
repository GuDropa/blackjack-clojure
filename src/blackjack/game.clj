(ns blackjack.game)

(defn random-card []
  (inc (rand-int 13)))



(defn player [name]
  {:player_name name,
   :cards [(random-card) (random-card)]
   :points nil})

(defn card-value-points [cards counter]
  (if (empty? cards)
    counter
    (let [card (first cards)]
      (cond
        (> card 10) (card-value-points (rest cards) (+ counter 10))
        (= card 1) (card-value-points (rest cards) (if (> counter 10) (+ counter 1) (+ counter 11)))
        :else (card-value-points (rest cards) (+ counter card))))))


(defn points [cards]
  (card-value-points cards 0))

