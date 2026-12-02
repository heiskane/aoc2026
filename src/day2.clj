(ns day2
  (:require [clojure.string :as str])
  (:require [clojure.test :as t])
  (:require [utils]))

(def example "rybryb")
(def waypoints (str/split "roygbv" #""))

(defn distance [pos target]
  (let [rel_pos (rem pos (count waypoints))
        tar_pos (.indexOf waypoints target)]
    (if (> tar_pos rel_pos)
      (- tar_pos rel_pos)
      (+ tar_pos (- (count waypoints) rel_pos)))))

(defn parse [instructions]
  (reduce
   (fn [pos target]
     (+ pos (distance pos target)))
   0 instructions))

(defn furthest [pos options]
  (->> (filter (set options) waypoints)
       (reduce #(assoc %1 %2 (distance pos %2)) (hash-map))
       (sort-by val >)
       (first)
       (key)))

(defn parse3
  ([instructions] (parse3 0 instructions))
  ([pos instructions]
   (if (empty? instructions)
     pos
     (let [f (furthest pos instructions)
           instructions (utils/vec-remove f instructions)]
       (recur (+ pos (distance pos f)) instructions)))))

(defn part1 [_]
  (let [instructions (str/split (slurp "inputs/day2") #"")]
    (println (parse instructions))))

(defn part2 [_]
  (let [instructions (str/split (utils/read-input "inputs/day2") #"")]
    (println (parse3 instructions))))

(defn tests [_] (t/run-tests 'day2))

(t/deftest examples1
  (t/testing "part1"
    (t/is (= (parse (str/split "obbvb" #"")) 16))
    (t/is (= (parse (str/split "roygbv" #"")) 11))
    (t/is (= (parse (str/split "vbgyor" #"")) 30))
    (t/is (= (parse (str/split "vvvvvv" #"")) 35))))

(t/deftest examples2
  (t/testing "part2"
    (t/is (= (parse3 (str/split "rybryb" #"")) 32))
    (t/is (= (parse3 (str/split "vrvbvg" #"")) 33))
    (t/is (= (parse3 (str/split "groovyyoyo" #"")) 55))
    (t/is (= (parse3 (str/split "roygbvroygbvroygbv" #"")) 103))))
