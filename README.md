# gUFO Functions and Operators 3.1

Namespace `https://hiltonroscoe.com/ns/gufo/xpath-functions#`. Turtle prefix `fo31`.

The pinned edition is XPath and XQuery Functions and Operators 3.1, W3C Recommendation 21 March 2017. This scaffold imports gUFO and markup. No domain class is declared.

## Gate

```powershell
.\ci\gate.ps1
```

On this machine, `JAVA_HOME` must point at a JDK 25 and `./mvnw test` is the same gate. Sibling checkouts supply the imports. `ci/upstream.lock` pins those commits. When the siblings are not next to this repository, pass `-Dgufo.sibling.root` to the directory that contains them.

`fo31:specQuote` is declared and unused.
