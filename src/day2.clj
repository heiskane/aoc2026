(ns day2
  (:require [clojure.string :as str])
  (:require [clojure.test :as t]))

(def example "vbgyor")
(def waypoints (str/split "roygbv" #""))

(defn distance [pos target]
  (let [rel_pos (rem pos (count waypoints))
        tar_pos (.indexOf waypoints target)]
    (if (> tar_pos rel_pos)
      (- tar_pos rel_pos)
      (+ tar_pos (- (count waypoints) rel_pos)))))

; keep as an example for recur
(defn parse
  ([targets] (parse 0 targets))
  ([pos targets]
   (if (empty? targets)
     pos
     (recur
      (+ pos (distance pos (first targets)))
      (rest targets)))))

(defn parse2 [instructions]
  (reduce
   (fn [pos target]
     (+ pos (distance pos target)))
   0 instructions))

(defn part1 [_]
  (let [instructions (str/split example #"")]
    (println (parse2 instructions))))

(defn tests [_] (t/run-tests 'day2))

(t/deftest examples
  (t/testing "examples"
    (t/is (= (parse2 (str/split "obbvb" #"")) 16))
    (t/is (= (parse2 (str/split "roygbv" #"")) 11))
    (t/is (= (parse2 (str/split "vbgyor" #"")) 30))
    (t/is (= (parse2 (str/split "vvvvvv" #"")) 35))))
