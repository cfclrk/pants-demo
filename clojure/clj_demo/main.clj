(ns clj-demo.main
  (:gen-class)
  (:require [clj-demo.core :as core]
            [clojure.pprint :refer [pprint]]))

(defn -main
  "Print the result of `clj-demo.core/run` for the command line arguments."
  [& args]
  (pprint (core/run args)))
