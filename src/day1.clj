(ns day1)

(require '[clojure.string :as str])

(def example "57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76")

(defn part1 [_]
  (->> (str/split (slurp "inputs/day1") #"\n")
       (map parse-double)
       ; Could use frequencies function but want to experiment with the syntax
       ; (reduce #(update %1 %2 (fnil inc 0)) (hash-map))
       (reduce #(assoc %1 %2 (inc (get %1 %2 0))) (hash-map))
       (sort-by val >)
       (take 3)
       (map key)
       (reduce *)
       (#(println (str (bigdec %1))))))

(defn part2 [_]
  (->> (str/split (slurp "inputs/day1") #"\n")
       (map parse-double)
       (reduce #(assoc %1 %2 (inc (get %1 %2 0))) (hash-map))
       (sort-by val >)
       (reverse)
       (take 3)
       (map key)
       (reduce *)
       (#(println (.toPlainString (bigdec %1))))))
