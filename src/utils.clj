(ns utils
  (:require [clojure.string :as str]))

(defn print-number [n]
  (println (.toPlainString (bigdec n))))

(defn vec-remove
  "remove elem in coll"
  [el coll]
  (let [pos (.indexOf coll el)]
    (if (< pos 0)
      coll
      (into (subvec coll 0 pos) (subvec coll (inc pos))))))

(defn read-input [file]
  (str/replace (slurp file) #"[\r\n]+$" ""))

(defn get-grid [grid x y]
  ; (println [x y])
  (-> grid
      (nth x)
      (nth y)))
