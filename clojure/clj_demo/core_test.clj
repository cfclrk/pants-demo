(ns clj-demo.core-test
  (:require [clj-demo.core :as core]
            [clojure.test :refer [deftest is]]))

(defn fake-ip-service
  "Stand in for the IP lookup service, so tests don't use the network."
  [url _opts]
  (is (= core/public-ip-url url))
  {:status 200 :body "203.0.113.7\n"})

(deftest run-test
  (is (= {:args ["--foo" "bar"]
          :clojure-version (clojure-version)
          :java-version (System/getProperty "java.version")
          :data-from-file "This is some text"
          :public-ip "203.0.113.7"}
         (core/run ["--foo" "bar"] fake-ip-service))))
