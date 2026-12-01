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

(defn find_n_largest [freq_map]
  (take 3
        (sort-by val > freq_map)))

(defn part1 [_]
  ; (println (slurp "inputs/day1"))
  ; use frequencies function
  ; use thread (-> or ->>)
  (println
   (reduce *
           (map key (find_n_largest (reduce
                                     #(update %1 %2 (fnil inc 0))
                                     (hash-map)
                                     (map parse-double (str/split example #"\n"))))))))
