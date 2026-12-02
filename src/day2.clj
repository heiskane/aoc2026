(ns day2
  (:require
   [clojure.string :as str]))

(def example "obbvb")
(def thing (str/split "roygbv" #""))

(defn travel [pos target]
  (let [rel_pos (rem pos (count thing))
        tar_pos (.indexOf thing target)]
    (if (> tar_pos rel_pos)
      (- tar_pos rel_pos)
      (+ tar_pos (- (count thing) rel_pos)))))

(defn part1 [_]
  (let [instructions (str/split example #"")]
    (println (travel 0 "r"))
    (println (map (partial travel 0) instructions))))
