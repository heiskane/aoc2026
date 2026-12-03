(ns day3
  (:require [clojure.string :as str])
  (:require [utils]))

(def example "##..#
##...
.1234
.5678
#9AB#")

(defn count-squares [grid x y]
  (if (not= "#" (utils/get-grid grid x y))
    0 ; definitely no squares

    (let [is-square #(= (utils/get-grid grid x y)
                        (utils/get-grid grid x (+ y %1))
                        (utils/get-grid grid (+ x %1) (+ y %1))
                        (utils/get-grid grid (+ x %1) y))]
      (->> (range 1 (- (count grid) x))
           (map is-square)
           (filter true?)
           (count)))))

(defn parse-input [input]
  (->> input
       (str/split-lines)
       (map #(str/split %1 #""))
       (vec)))

(defn part1 [_]
  (-> example
      (parse-input)
      (count-squares 0 0)
      (println)))
