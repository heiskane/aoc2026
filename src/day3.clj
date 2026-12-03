(ns day3
  (:require [clojure.string :as str])
  (:require [utils]))

(def example "#a..#
.....
.....
.....
#...#")

(defn asdf [input]
  (println (utils/get-grid input 0 1)))

(defn parse-input [input]
  (->> input
       (str/split-lines)
       (map #(str/split %1 #""))
       (vec)))

(defn part1 [_]
  (->> example
       (parse-input)
       (asdf)))
