# gUFO Functions and Operators 3.1

Namespace `https://hiltonroscoe.com/ns/gufo/xpath-functions#`. Turtle prefix `fo31`.

The pinned edition is XPath and XQuery Functions and Operators 3.1, W3C Recommendation 21 March 2017. This ontology owns the function and operator signatures of that recommendation.

A user-callable signature is an individual of `fo31:FunctionSignature` and of `xdm:FunctionItem`. `xdm:FunctionItem` is not redeclared. An operator signature is an individual of `fo31:OperatorSignature`. The `op` prefix has no namespace, so that individual is not a function item. Bodies, operator tables, and IEEE 754 edge cases stay recorded. `fo31:fnDeepEqual` is the individual for `fn:deep-equal`. The pairwise comparison is not an OWL axiom.

The spine imports gUFO, markup, XPath 3.1, and XDM 3.1. XML 1.0, XML 1.1, and XPath 1.0 are cited and are not imported.

## Gate

```powershell
.\ci\gate.ps1
```

On this machine, `JAVA_HOME` must point at a JDK 25 and `./mvnw test` is the same gate. Sibling checkouts supply the imports. `ci/upstream.lock` pins those commits. When the siblings are not next to this repository, pass `-Dgufo.sibling.root` to the directory that contains them.

`fo31:specQuote` is declared and unused.
