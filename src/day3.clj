(ns day3
  (:require [clojure.string :as str])
  (:require [utils]))

(def example ".#...
....#
.....
#....
...#.")

(defn debug [x]
  (println x) x)

(defn rotate [tl tr br bl]
  (vec [[(first tl) (+ 1 (second tl))]
        [(+ 1 (first tr)) (second tr)]
        [(first br) (- (second br) 1)]
        [(- (first bl) 1) (second bl)]]))

(defn get-rotations [x y size]
  ; (println ["get-rotations" x y size])
  (let [tl [x y]
        tr [x (+ y size)]
        br [(+ x size) (+ y size)]
        bl [(+ x size) y]]
    (reduce
     (fn [acc _item] (conj acc (apply rotate (last acc))))
     [[tl tr br bl]]
     (range 1 size))
    ; (println [(count grid) x y])
    ; (println size)
    ; (println [tl tr br bl])
    ; (println (map #(utils/get-grid grid (first %1) (second %1)) [tl tr br bl]))
    ; (println (utils/get-grid grid x y))
    ; (println (map #(utils/get-grid grid (first %1) (second %1)) (rotate tl tr br bl)))
    ))

(defn is-square [x y grid size]
  (= (utils/get-grid grid x y)
     (utils/get-grid grid x (+ y size))
     (utils/get-grid grid (+ x size) (+ y size))
     (utils/get-grid grid (+ x size) y)))

(defn count-squares [x y grid]
  (if (or (not= "#" (utils/get-grid grid x y)) (= x (- 1 (count grid))) (= y (- 1 (count grid))))
    0 ; definitely no squares
    (->> (range 1 (min ; lets not overflow
                   (- (count grid) x)
                   (- (count grid) y)))
         (map #(is-square x y grid %1))
         (filter true?)
         (count))))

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
  (let [grid (-> (utils/read-input "inputs/day3") (parse-input))]
    (->> (grid-points grid)
         (reduce (fn [acc, [x y]] (+ acc (count-squares x y grid))) 0)
         (println))))

(defn count-squares2 [x y grid]
  (if (or (not= "#" (utils/get-grid grid x y)) (= x (- 1 (count grid))) (= y (- 1 (count grid))))
    []; definitely no squares
    (->> (range 1 (min ; lets not overflow
                   (- (count grid) x)
                   (- (count grid) y)))
         (debug)
         (map #(get-rotations x y %1))
         (debug)
         (map
          (fn [points]
            ; (println ["points" points])
            (map
             (fn [points2] (map #(utils/get-grid grid (first %1) (second %1)) points2))
             ; #(println ["asdf" %1])
             points)))
         (vec))))

(defn part2 [_]
  (let [grid (-> example (parse-input))
        points (grid-points grid)]
    (doseq [[x y] points]
      (println (count-squares2 x y grid)))))
    ; (-> (map (fn [[x y]] (count-squares2 x y grid)) points)
    ;     (println))))
