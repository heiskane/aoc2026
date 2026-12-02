(ns day2
  (:require
   [clojure.string :as str]))

(def example "vvvvvv")
(def waypoints (str/split "roygbv" #""))

(defn distance [pos target]
  (let [rel_pos (rem pos (count waypoints))
        tar_pos (.indexOf waypoints target)]
    (if (> tar_pos rel_pos)
      (- tar_pos rel_pos)
      (+ tar_pos (- (count waypoints) rel_pos)))))

; TODO: handle with reduce instead
(defn parse
  ([targets] (parse 0 targets))
  ([pos targets]
   (if (empty? targets)
     pos
     (recur
      (+ pos (distance pos (first targets)))
      (rest targets)))))

(defn part1 [_]
  (let [instructions (str/split example #"")]
    (println (parse instructions))))
