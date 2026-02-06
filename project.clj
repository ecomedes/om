(defproject org.omcljs/om "1.0.0-beta5"
  :description "ClojureScript interface to Facebook's React"
  :url "http://github.com/swannodette/om"
  :license {:name "Eclipse"
            :url "http://www.eclipse.org/legal/epl-v10.html"}

  :source-paths ["src/main"]
  :test-paths ["src/test"]

  :dependencies [[org.clojure/clojure "1.12.0" :scope "provided"]
                 [org.clojure/clojurescript "1.11.132" :scope "provided"]
                 [org.clojure/data.json "2.5.2" :scope "provided"]
                 [com.cognitect/transit-clj "1.0.333"]
                 [com.cognitect/transit-cljs "0.8.280"]]

  :jar-exclusions [#".DS_Store" #"dev" #"devcards" #"test"
                   #"index.html" #"public" #"om/core\.cljs"])
