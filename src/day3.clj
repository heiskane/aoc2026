(ns day3
  (:require [clojure.string :as str])
  (:require [utils]))

(def example "#####
#####
#####
#####
#####")

(defn debug [x]
  (println x) x)

(defn count-squares [x y grid]
  ; (println ["count-squares" x y])
  ; (println ["count-squares" (range 1 (- (count grid) x))])
  ; (println [(count grid)])
  (if (or (not= "#" (utils/get-grid grid x y)) (= x (- 1 (count grid))) (= y (- 1 (count grid))))
    0 ; definitely no squares

    (let [is-square #(= (utils/get-grid grid x y)
                        (utils/get-grid grid x (+ y %1))
                        (utils/get-grid grid (+ x %1) (+ y %1))
                        (utils/get-grid grid (+ x %1) y))]
      ; TODO: distance to edge might be different in different directions
      (->> (range 1 (- (count grid) x))
           ; (debug)
           (map is-square)
           (filter true?)
           (count)))))

(defn parse-input [input]
  (->> input
       (str/split-lines)
       (map #(str/split %1 #""))
       (vec)))

(defn grid-points [grid]
  (for [[y row] (map-indexed vector grid)
        [x _] (map-indexed vector row)]
    [x y]))

(defn part1 [_]
  (let [grid (-> example (parse-input))]
    (->> (grid-points grid)
         ; (debug)
         (reduce (fn [acc, [x y]] (+ acc (count-squares x y grid))) 0)
         (println))))

(defn testme [_]
  (let [grid (-> example (parse-input))]
    (println (grid-points grid))
    (count-squares 5 5 grid)))
