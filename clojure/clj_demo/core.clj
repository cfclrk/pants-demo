(ns clj-demo.core
  (:require [clj-http.client :as http]
            [clojure.java.io :as io]
            [clojure.string :as str]))

(def public-ip-url "https://checkip.amazonaws.com")

(defn public-ip
  "Return this machine's public IP address"
  [http-get]
  (-> (http-get public-ip-url {:socket-timeout 10000 :connection-timeout 10000})
      :body
      str/trim))

(defn run
  "Run this program with the given command line arguments, and return a map.

  This is the programmatic entry point. `clj-demo.main/-main` is the CLI one."
  ([args] (run args http/get))
  ([args http-get]
   {:args (vec args)
    :clojure-version (clojure-version)
    :java-version (System/getProperty "java.version")
    :data-from-file (str/trim (slurp (io/resource "clj_demo/some_data.txt")))
    :public-ip (public-ip http-get)}))
