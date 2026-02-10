(ns om.react
  (:require ["react" :as react]
            ["react-dom" :as react-dom]
            ["react-dom/client" :as react-dom-client]
            [goog.object :as gobj]))

(def Component react/Component)
(def createElement react/createElement)
(def createRef react/createRef)

(def render react-dom/render)
(def findDOMNode react-dom/findDOMNode)
(def unmountComponentAtNode react-dom/unmountComponentAtNode)

;; React 18 createRoot API
(def createRoot react-dom-client/createRoot)

(defn clone-component-prototype
  "Returns a clone of React.Component.prototype. Used by defui macro."
  []
  (gobj/clone (.-prototype Component)))
