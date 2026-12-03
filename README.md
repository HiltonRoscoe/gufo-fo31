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

## Event-B

The spine `https://hiltonroscoe.com/ns/gufo/xpath-functions#` declares no domain class, so no machine is published at that IRI. Domain classes are in the library document. The two event classes are `fo31:FunctionApplication` and `fo31:Cast`.

XPath 3.1 at `7c2b479e04bf8927ba017f2eb94a06944399ba9c`, XDM 3.1, and markup are not restated. In particular, the empty optional cast is the XPath machine `cast-empty` and is not copied. Concepts imported from those ontologies are carriers. A pin bump is a separate pull request.

Each development is a Camille context, an abstract machine, and a concrete flag refinement. The flag glues one phase to a BOOL variable. It is machine state, not a second class, and it does not stand in for a formula EventBText rejects. Rejected formulas and undetermined choices are `recorded` in `eventb/behavior-coverage.ttl`. Appendix B, the error summary, has no row: an error code is not a passage.

| Development | Clause | What the phase records |
|---|---|---|
| `eventb/function-application/` | 1.4, and the failures of 4.2 and 5.3.5, and 4.2.7 | `pending`, then `valued` or `failed` |
| `eventb/collation-choice/` | 5.3.5 | `pending`, then `chosen` |
| `eventb/cast-type-error/` | 19 and 19.1 | `pending`, then `typeError` |
| `eventb/fn-not/` | 7.3.2 | `pending`, then `notTrue` or `notFalse` |
| `eventb/fn-empty/` | 14.1.1 | `pending`, then `emptyTrue` or `emptyFalse` |
| `eventb/fn-exists/` | 14.1.2 | `pending`, then `existsTrue` or `existsFalse` |
| `eventb/boolean-compare/` | 7.2, 7.2.1, 7.2.2, 7.2.3 | `pending`, then `comparedTrue` |

The Rodin proof is the `eventb / rodin` job. It calls the shared workflow pinned at `e64cf4a7ad3b50714a156a2d5d8e41d7bf85b6b1`.

### Clause by clause

A row whose account names a development is a behavioral transition of a library event class. Every other row has no machine. The account says which reading produced that decision.

| Clause | Title | Account |
|---|---|---|
| 1 | Introduction | The introduction classifies the recommendation. It states no transition. |
| 1.1 | Conformance | Conformance classifies the host and the implementation. The Unicode version and the choice of XML Schema 1.0 or 1.1 are implementation-defined, so fo31:EventB-rec-conformance is unresolved and there is no machine. |
| 1.2 | Namespaces and prefixes | Namespaces and prefixes classify the bindings. There is no before and no after. |
| 1.3 | Function overloading | Overloading classifies signatures: one name and one arity are one signature. There is no before and no after. |
| 1.4 | Function signatures and descriptions | ApplySignature models the call. From pending the phase becomes valued or failed. apply_value returns one sequence, apply_error fails the call, collation_unsupported and collation_unresolved are the clause 5.3.5 failures, decimal_overflow is the xs:decimal overflow failure, and unary_plus returns the operand. Numeric promotion is recorded, not machined: EventBText rejects promote() as an unknown operator, and it rejects ¬(viaFloat). Subtype substitution does not choose a different after-state. |
| 1.5 | Options | An unknown option must be ignored. EventBText rejects kept ≔ options∖{extra} at '∖', so that sentence is recorded and is not a flag. The meaning of an implementation-defined option is unresolved. |
| 1.6 | Type System | The type system is the XML Schema hierarchy. This recommendation does not redeclare it, and the section states no transition. |
| 1.6.1 | Item Types | Item types classify sequence types. There is no before and no after. |
| 1.6.2 | Schema Type Hierarchy | The schema type hierarchy is imported through the datatype ontology and is not redeclared. There is no before and no after. |
| 1.6.3 | Atomic Type Hierarchy | The atomic type hierarchy is the same imported classification. There is no before and no after. |
| 1.7 | Terminology | The terminology section defines words used later. A definition is not a transition. |
| 1.7.1 | Strings, characters, and codepoints | Strings, characters, and codepoints are defined here. The definitions are not a transition. |
| 1.7.2 | Namespaces and URIs | The clause defines namespace and URI words. It states no transition. Resolving a URI is clause 6.1 and is recorded. |
| 1.7.3 | Conformance terminology | The clause defines the conformance words must, may, and should. It states no transition. |
| 1.7.4 | Properties of functions | Pairwise identical results use a quantifier. EventBText rejects ∀item·item∈left⇒same(item) at '∀', so that sentence is recorded. Ordering, node identity, the fn:doc and fn:collection option, and positive function-item identity are implementation-dependent and are recorded as unresolved. |
| 2 | Accessors | The section groups the accessor functions. Each accessor returns an XDM property, and the XDM machines are not restated. |
| 2.1 | fn:node-name | fn:node-name returns an XDM node property. The XDM accessor machines are not restated, and the returned value is not a flag. |
| 2.2 | fn:nilled | fn:nilled returns an XDM node property. The XDM accessor machines are not restated, and the returned value is not a flag. |
| 2.3 | fn:string | fn:string returns an XDM node property. The XDM accessor machines are not restated, and the returned value is not a flag. |
| 2.4 | fn:data | fn:data returns an XDM node property. The XDM accessor machines are not restated, and the returned value is not a flag. |
| 2.5 | fn:base-uri | fn:base-uri returns an XDM node property. The XDM accessor machines are not restated, and the returned value is not a flag. |
| 2.6 | fn:document-uri | fn:document-uri returns an XDM node property. The XDM accessor machines are not restated, and the returned value is not a flag. |
| 3 | Errors and diagnostics | The section groups error and trace functions. An error code is not a passage. |
| 3.1 | Raising errors | The section groups fn:error. The refusal to return is the recorded formula on 3.1.1. |
| 3.1.1 | fn:error | fn:error raises and does not return. EventBText rejects ¬(returned) at '¬', so that sentence is recorded and is not an event that fails every call. An omitted description or error object is implementation-dependent and is recorded as unresolved. |
| 3.2 | Diagnostic tracing | The section groups fn:trace. The trace value is a computed sequence and is not a flag. |
| 3.2.1 | fn:trace | fn:trace returns a diagnostic value. The refusal of fn:error to return is the recorded formula on 3.1.1. This result is not a flag. |
| 4 | Functions and operators on numerics | The section groups the numeric functions. Arithmetic formulas that EventBText rejects are recorded on the operator clauses. |
| 4.1 | Numeric types | Numeric types classify the operands. Atomic values stay one imported class, not one class per datatype. |
| 4.2 | Arithmetic operators on numeric values | decimal_overflow refines apply and ends failed when an xs:decimal operation overflows. Float and double overflow and underflow, and limited-precision integer arithmetic, are recorded as unresolved because the edition lists options and does not choose. A NaN operand is recorded because EventBText reports an undeclared NaN. |
| 4.2.1 | op:numeric-add | op:numeric-add computes a sum. EventBText rejects sum ≔ left+right at '+'. The sentence is recorded and is not a flag. |
| 4.2.2 | op:numeric-subtract | op:numeric-subtract computes a difference. EventBText rejects diff ≔ left-right at '-'. The sentence is recorded and is not a flag. |
| 4.2.3 | op:numeric-multiply | op:numeric-multiply computes a product. EventBText rejects prod ≔ left*right at '*'. The sentence is recorded and is not a flag. |
| 4.2.4 | op:numeric-divide | op:numeric-divide computes a quotient. EventBText rejects quot ≔ left/right at '/'. The sentence is recorded and is not a flag. |
| 4.2.5 | op:numeric-integer-divide | op:numeric-integer-divide computes an integer quotient. EventBText rejects idiv() as an unknown operator. The sentence is recorded and is not a flag. |
| 4.2.6 | op:numeric-mod | op:numeric-mod computes a remainder. EventBText rejects mod() as an unknown operator. The sentence is recorded and is not a flag. |
| 4.2.7 | op:numeric-unary-plus | unary_plus refines apply. The result sequence is the argument sequence, which is what op:numeric-unary-plus returns, and the phase is valued. |
| 4.2.8 | op:numeric-unary-minus | op:numeric-unary-minus negates its operand. EventBText rejects result ≔ -arg at '-'. The sentence is recorded and is not a flag. |
| 4.3 | Comparison operators on numeric values | The section groups numeric comparisons. Each operator's formula is recorded on its own clause. |
| 4.3.1 | op:numeric-equal | op:numeric-equal is numeric comparison, not individual identity. EventBText rejects numericEqual() as an unknown operator. The sentence is recorded and is not a flag. |
| 4.3.2 | op:numeric-less-than | op:numeric-less-than is numeric comparison. EventBText rejects numericLess() as an unknown operator. The sentence is recorded and is not a flag. |
| 4.3.3 | op:numeric-greater-than | op:numeric-greater-than is numeric comparison. EventBText rejects numericGreater() as an unknown operator. The sentence is recorded and is not a flag. |
| 4.4 | Functions on numeric values | The section groups numeric functions such as absolute value and rounding. Each result is a computed number and is not a flag. |
| 4.4.1 | fn:abs | fn:abs returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.4.2 | fn:ceiling | fn:ceiling returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.4.3 | fn:floor | fn:floor returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.4.4 | fn:round | fn:round returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.4.5 | fn:round-half-to-even | fn:round-half-to-even returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.5 | Parsing numbers | The section groups parsers from strings to numbers. The parsed value is a computed number and is not a flag. |
| 4.5.1 | fn:number | fn:number returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.6 | Formatting integers | The section groups integer pictures. The picture is a shape, and the formatted string is a computed value, not a flag. |
| 4.6.1 | fn:format-integer | fn:format-integer returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.7 | Formatting numbers | The section groups decimal formatting. A decimal format is a classification of options, and the formatted string is a computed value. |
| 4.7.1 | Defining a decimal format | A decimal format classifies the pictures and separators. There is no before and no after. |
| 4.7.2 | fn:format-number | fn:format-number returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.7.3 | Syntax of the picture string | The picture-string grammar is a shape. The parts co-exist, so there is no phase. |
| 4.7.4 | Analyzing the picture string | Analyzing a picture classifies its parts. The parts co-exist, so there is no phase. |
| 4.7.5 | Formatting the number | Formatting applies a picture to a number. The formatted string is a computed value and is not a flag. |
| 4.8 | Trigonometric and exponential functions | The section groups the trigonometric and exponential functions. Each result is a computed number and is not a flag. |
| 4.8.1 | math:pi | math:pi returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.2 | math:exp | math:exp returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.3 | math:exp10 | math:exp10 returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.4 | math:log | math:log returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.5 | math:log10 | math:log10 returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.6 | math:pow | math:pow returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.7 | math:sqrt | math:sqrt returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.8 | math:sin | math:sin returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.9 | math:cos | math:cos returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.10 | math:tan | math:tan returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.11 | math:asin | math:asin returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.12 | math:acos | math:acos returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.13 | math:atan | math:atan returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.8.14 | math:atan2 | math:atan2 returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 4.9 | Random Numbers | The section groups random numbers. fn:random-number-generator is nondeterministic, and the edition does not choose one sequence, so there is no single after-state and no machine. |
| 4.9.1 | fn:random-number-generator | fn:random-number-generator returns a computed number. It is not replaced by a flag, and it is not a second numeric type. |
| 5 | Functions on strings | The section groups the string functions. Concatenation is the recorded formula on 5.4.1. |
| 5.1 | String types | String types classify the operands. There is no before and no after. |
| 5.2 | Functions to assemble and disassemble strings | The section groups functions that assemble and split strings. Concatenation is recorded. A codepoint list is a computed sequence and is not a flag. |
| 5.2.1 | fn:codepoints-to-string | fn:codepoints-to-string returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.2.2 | fn:string-to-codepoints | fn:string-to-codepoints returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.3 | Comparison of strings | The section groups string comparison. Choosing a collation is the machine on 5.3.5. |
| 5.3.1 | Collations | A collation classifies a comparison. The URI is part of the collation. There is no before and no after. |
| 5.3.2 | The Unicode Codepoint Collation | The codepoint collation is one named individual. The clause classifies it. There is no before and no after. |
| 5.3.3 | The Unicode Collation Algorithm | The Unicode Collation Algorithm classifies the collation parameters. There is no before and no after. |
| 5.3.4 | The HTML ASCII Case-Insensitive Collation | The HTML ASCII case-insensitive collation is one named individual. The clause classifies it. |
| 5.3.5 | Choosing a collation | ChooseCollation selects a supported explicit collation or a supported default collation, and the phase becomes chosen. An unsupported collation and a relative URI that does not resolve refine apply and end failed. Which URIs are supported is recorded as unresolved. |
| 5.3.6 | fn:compare | fn:compare returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.3.7 | fn:codepoint-equal | fn:codepoint-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 5.3.8 | fn:collation-key | fn:collation-key returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.3.9 | fn:contains-token | fn:contains-token returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.4 | Functions on string values | The section groups functions on string values. Concatenation is recorded on 5.4.1. The other results are computed strings and are not flags. |
| 5.4.1 | fn:concat | fn:concat joins strings. EventBText rejects result ≔ left⌢right at '⌢'. The sentence is recorded and is not a flag. |
| 5.4.2 | fn:string-join | fn:string-join returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.4.3 | fn:substring | fn:substring returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.4.4 | fn:string-length | fn:string-length returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.4.5 | fn:normalize-space | fn:normalize-space returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.4.6 | fn:normalize-unicode | fn:normalize-unicode returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.4.7 | fn:upper-case | fn:upper-case returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.4.8 | fn:lower-case | fn:lower-case returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.4.9 | fn:translate | fn:translate returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.5 | Functions based on substring matching | The section groups substring matching. A match position is a computed number and is not a flag. |
| 5.5.1 | fn:contains | fn:contains returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.5.2 | fn:starts-with | fn:starts-with returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.5.3 | fn:ends-with | fn:ends-with returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.5.4 | fn:substring-before | fn:substring-before returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.5.5 | fn:substring-after | fn:substring-after returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.6 | String functions that use regular expressions | The section groups regular-expression functions. The grammar is a shape. A match result is a computed sequence and is not a flag. |
| 5.6.1 | Regular expression syntax | The regular-expression grammar is a shape. The productions co-exist, so there is no phase. |
| 5.6.1.1 | Matching the Start and End of the String | Matching the Start and End of the String is a production of the regular-expression grammar. The parts co-exist, so the clause is a shape and has no machine. |
| 5.6.1.2 | Reluctant Quantifiers | Reluctant Quantifiers is a production of the regular-expression grammar. The parts co-exist, so the clause is a shape and has no machine. |
| 5.6.1.3 | Captured Sub-Expressions | Captured Sub-Expressions is a production of the regular-expression grammar. The parts co-exist, so the clause is a shape and has no machine. |
| 5.6.1.4 | Back-References | Back-References is a production of the regular-expression grammar. The parts co-exist, so the clause is a shape and has no machine. |
| 5.6.1.5 | Unicode Block Names | Unicode Block Names is a production of the regular-expression grammar. The parts co-exist, so the clause is a shape and has no machine. |
| 5.6.2 | Flags | The flags classify how a regular expression is matched. There is no before and no after. |
| 5.6.3 | fn:matches | fn:matches returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.6.4 | fn:replace | fn:replace returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.6.5 | fn:tokenize | fn:tokenize returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 5.6.6 | fn:analyze-string | fn:analyze-string returns a computed string or a match. It is not replaced by a flag. Concatenation is the recorded formula on 5.4.1. |
| 6 | Functions that manipulate URIs | The section groups URI functions. Resolving a URI is the recorded formula on 6.1. |
| 6.1 | fn:resolve-uri | fn:resolve-uri resolves one URI against another. EventBText rejects resolve() as an unknown operator. The XPath relative-URI machine is not restated. The sentence is recorded and is not a flag. |
| 6.2 | fn:encode-for-uri | fn:encode-for-uri returns a computed URI or a boolean about a URI. Resolving a URI is the recorded formula on 6.1. This result is not a flag. |
| 6.3 | fn:iri-to-uri | fn:iri-to-uri returns a computed URI or a boolean about a URI. Resolving a URI is the recorded formula on 6.1. This result is not a flag. |
| 6.4 | fn:escape-html-uri | fn:escape-html-uri returns a computed URI or a boolean about a URI. Resolving a URI is the recorded formula on 6.1. This result is not a flag. |
| 7 | Functions and operators on Boolean values | The section groups the boolean functions. The true outcomes of the three operators, and fn:not, fn:empty's neighbor tests, are machines. The constructors and the effective boolean value are recorded. |
| 7.1 | Boolean constant functions | The section groups the boolean constants. Both constructors are recorded because the formulas contain a quotation mark. |
| 7.1.1 | fn:true | fn:true is defined as the constructor xs:boolean of the character 1. EventBText rejects that formula at the quotation mark. The prelude constant is not substituted. The sentence is recorded and is not a flag. |
| 7.1.2 | fn:false | fn:false is defined as the constructor xs:boolean of the character 0. EventBText rejects that formula at the quotation mark. The prelude constant is not substituted. The sentence is recorded and is not a flag. |
| 7.2 | Operators on Boolean values | CompareBooleans is the true outcome of a boolean operator. equal_same, less_than, and greater_than are the three cases the edition states. |
| 7.2.1 | op:boolean-equal | equal_same requires the two boolean values to be the same element and ends comparedTrue. The false result is recorded because EventBText rejects ¬(left=right). |
| 7.2.2 | op:boolean-less-than | less_than requires false then true and ends comparedTrue. |
| 7.2.3 | op:boolean-greater-than | greater_than requires true then false and ends comparedTrue. |
| 7.3 | Functions on Boolean values | The section groups fn:boolean and fn:not. fn:not is the machine on 7.3.2. fn:boolean is the recorded zero-length formula. |
| 7.3.1 | fn:boolean | fn:boolean is the effective boolean value. EventBText rejects length=0 at '0'. The sentence is recorded. fn:not takes the value as a parameter and does not restate this rule. |
| 7.3.2 | fn:not | NotFlip takes the effective boolean value as a parameter. False becomes notTrue and true becomes notFalse. Computing that value is clause 7.3.1 and is not this machine. |
| 8 | Functions and operators on durations | The section groups duration functions. Addition and subtraction use the operators EventBText rejects on 4.2.1 and 4.2.2, and those formulas are not replaced by flags. |
| 8.1 | Two totally ordered subtypes of duration | The two duration subtypes are a classification. They are not redeclared as separate carriers. |
| 8.2 | Comparison operators on durations | The section groups duration comparisons. A duration comparison is not individual identity and is not a flag. |
| 8.2.1 | op:yearMonthDuration-less-than | op:yearMonthDuration-less-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 8.2.2 | op:yearMonthDuration-greater-than | op:yearMonthDuration-greater-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 8.2.3 | op:dayTimeDuration-less-than | op:dayTimeDuration-less-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 8.2.4 | op:dayTimeDuration-greater-than | op:dayTimeDuration-greater-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 8.2.5 | op:duration-equal | op:duration-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 8.3 | Component extraction functions on durations | The section groups component extraction. Each component is a computed number and is not a flag. |
| 8.3.1 | fn:years-from-duration | fn:years-from-duration returns a duration component or a computed duration. It is not a flag. |
| 8.3.2 | fn:months-from-duration | fn:months-from-duration returns a duration component or a computed duration. It is not a flag. |
| 8.3.3 | fn:days-from-duration | fn:days-from-duration returns a duration component or a computed duration. It is not a flag. |
| 8.3.4 | fn:hours-from-duration | fn:hours-from-duration returns a duration component or a computed duration. It is not a flag. |
| 8.3.5 | fn:minutes-from-duration | fn:minutes-from-duration returns a duration component or a computed duration. It is not a flag. |
| 8.3.6 | fn:seconds-from-duration | fn:seconds-from-duration returns a duration component or a computed duration. It is not a flag. |
| 8.4 | Arithmetic operators on durations | The section groups duration arithmetic. The operators are the rejected formulas recorded for numeric addition, subtraction, multiplication, and division. |
| 8.4.1 | op:add-yearMonthDurations | op:add-yearMonthDurations adds two values. EventBText rejects sum ≔ left+right at '+', recorded on clause 4.2.1. This clause is not given a flag in place of that formula. |
| 8.4.2 | op:subtract-yearMonthDurations | op:subtract-yearMonthDurations subtracts or negates. EventBText rejects the '-' operator, recorded on clauses 4.2.2 and 4.2.8. This clause is not given a flag in place of that formula. |
| 8.4.3 | op:multiply-yearMonthDuration | op:multiply-yearMonthDuration multiplies. EventBText rejects prod ≔ left*right at '*', recorded on clause 4.2.3. This clause is not given a flag in place of that formula. |
| 8.4.4 | op:divide-yearMonthDuration | op:divide-yearMonthDuration divides. EventBText rejects the division formula, recorded on clauses 4.2.4 and 4.2.5. This clause is not given a flag in place of that formula. |
| 8.4.5 | op:divide-yearMonthDuration-by-yearMonthDuration | op:divide-yearMonthDuration-by-yearMonthDuration divides. EventBText rejects the division formula, recorded on clauses 4.2.4 and 4.2.5. This clause is not given a flag in place of that formula. |
| 8.4.6 | op:add-dayTimeDurations | op:add-dayTimeDurations adds two values. EventBText rejects sum ≔ left+right at '+', recorded on clause 4.2.1. This clause is not given a flag in place of that formula. |
| 8.4.7 | op:subtract-dayTimeDurations | op:subtract-dayTimeDurations subtracts or negates. EventBText rejects the '-' operator, recorded on clauses 4.2.2 and 4.2.8. This clause is not given a flag in place of that formula. |
| 8.4.8 | op:multiply-dayTimeDuration | op:multiply-dayTimeDuration multiplies. EventBText rejects prod ≔ left*right at '*', recorded on clause 4.2.3. This clause is not given a flag in place of that formula. |
| 8.4.9 | op:divide-dayTimeDuration | op:divide-dayTimeDuration divides. EventBText rejects the division formula, recorded on clauses 4.2.4 and 4.2.5. This clause is not given a flag in place of that formula. |
| 8.4.10 | op:divide-dayTimeDuration-by-dayTimeDuration | op:divide-dayTimeDuration-by-dayTimeDuration divides. EventBText rejects the division formula, recorded on clauses 4.2.4 and 4.2.5. This clause is not given a flag in place of that formula. |
| 9 | Functions and operators on dates and times | The section groups date and time functions. Arithmetic uses the rejected numeric operators and is not a flag. |
| 9.1 | Date and time types | Date and time types classify the operands. They are not redeclared. |
| 9.1.1 | Limits and precision | Limits and precision are implementation-defined bounds. The edition does not choose one value, so there is no single after-state. |
| 9.2 | Date/time datatype values | The clause describes the parts of a date or time value. The parts co-exist, so there is no phase. |
| 9.2.1 | Examples | The examples illustrate values. An example is not a transition. |
| 9.3 | Constructing a dateTime | The section groups the dateTime constructor. The constructed value is a computed atomic value and is not a flag. |
| 9.3.1 | fn:dateTime | fn:dateTime returns a date, a time, or a component. It is not a flag. |
| 9.4 | Comparison operators on duration, date and time values | The section groups date and time comparisons. Those comparisons are not individual identity and are not flags. |
| 9.4.1 | op:dateTime-equal | op:dateTime-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.2 | op:dateTime-less-than | op:dateTime-less-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.3 | op:dateTime-greater-than | op:dateTime-greater-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.4 | op:date-equal | op:date-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.5 | op:date-less-than | op:date-less-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.6 | op:date-greater-than | op:date-greater-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.7 | op:time-equal | op:time-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.8 | op:time-less-than | op:time-less-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.9 | op:time-greater-than | op:time-greater-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.10 | op:gYearMonth-equal | op:gYearMonth-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.11 | op:gYear-equal | op:gYear-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.12 | op:gMonthDay-equal | op:gMonthDay-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.13 | op:gMonth-equal | op:gMonth-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.4.14 | op:gDay-equal | op:gDay-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 9.5 | Component extraction functions on dates and times | The section groups component extraction. Each component is a computed value and is not a flag. |
| 9.5.1 | fn:year-from-dateTime | fn:year-from-dateTime returns a date, a time, or a component. It is not a flag. |
| 9.5.2 | fn:month-from-dateTime | fn:month-from-dateTime returns a date, a time, or a component. It is not a flag. |
| 9.5.3 | fn:day-from-dateTime | fn:day-from-dateTime returns a date, a time, or a component. It is not a flag. |
| 9.5.4 | fn:hours-from-dateTime | fn:hours-from-dateTime returns a date, a time, or a component. It is not a flag. |
| 9.5.5 | fn:minutes-from-dateTime | fn:minutes-from-dateTime returns a date, a time, or a component. It is not a flag. |
| 9.5.6 | fn:seconds-from-dateTime | fn:seconds-from-dateTime returns a date, a time, or a component. It is not a flag. |
| 9.5.7 | fn:timezone-from-dateTime | fn:timezone-from-dateTime returns a date, a time, or a component. It is not a flag. |
| 9.5.8 | fn:year-from-date | fn:year-from-date returns a date, a time, or a component. It is not a flag. |
| 9.5.9 | fn:month-from-date | fn:month-from-date returns a date, a time, or a component. It is not a flag. |
| 9.5.10 | fn:day-from-date | fn:day-from-date returns a date, a time, or a component. It is not a flag. |
| 9.5.11 | fn:timezone-from-date | fn:timezone-from-date returns a date, a time, or a component. It is not a flag. |
| 9.5.12 | fn:hours-from-time | fn:hours-from-time returns a date, a time, or a component. It is not a flag. |
| 9.5.13 | fn:minutes-from-time | fn:minutes-from-time returns a date, a time, or a component. It is not a flag. |
| 9.5.14 | fn:seconds-from-time | fn:seconds-from-time returns a date, a time, or a component. It is not a flag. |
| 9.5.15 | fn:timezone-from-time | fn:timezone-from-time returns a date, a time, or a component. It is not a flag. |
| 9.6 | Timezone adjustment functions on dates and time values | The section groups timezone adjustment. The adjusted value is computed and is not a flag. |
| 9.6.1 | fn:adjust-dateTime-to-timezone | fn:adjust-dateTime-to-timezone returns a date, a time, or a component. It is not a flag. |
| 9.6.2 | fn:adjust-date-to-timezone | fn:adjust-date-to-timezone returns a date, a time, or a component. It is not a flag. |
| 9.6.3 | fn:adjust-time-to-timezone | fn:adjust-time-to-timezone returns a date, a time, or a component. It is not a flag. |
| 9.7 | Arithmetic operators on durations, dates and times | The section groups date and duration arithmetic. The operators are the rejected formulas recorded for addition and subtraction. |
| 9.7.1 | Limits and precision | Limits and precision of date arithmetic are implementation-defined. The edition does not choose one value. |
| 9.7.2 | op:subtract-dateTimes | op:subtract-dateTimes subtracts or negates. EventBText rejects the '-' operator, recorded on clauses 4.2.2 and 4.2.8. This clause is not given a flag in place of that formula. |
| 9.7.3 | op:subtract-dates | op:subtract-dates subtracts or negates. EventBText rejects the '-' operator, recorded on clauses 4.2.2 and 4.2.8. This clause is not given a flag in place of that formula. |
| 9.7.4 | op:subtract-times | op:subtract-times subtracts or negates. EventBText rejects the '-' operator, recorded on clauses 4.2.2 and 4.2.8. This clause is not given a flag in place of that formula. |
| 9.7.5 | op:add-yearMonthDuration-to-dateTime | op:add-yearMonthDuration-to-dateTime adds two values. EventBText rejects sum ≔ left+right at '+', recorded on clause 4.2.1. This clause is not given a flag in place of that formula. |
| 9.7.6 | op:add-dayTimeDuration-to-dateTime | op:add-dayTimeDuration-to-dateTime adds two values. EventBText rejects sum ≔ left+right at '+', recorded on clause 4.2.1. This clause is not given a flag in place of that formula. |
| 9.7.7 | op:subtract-yearMonthDuration-from-dateTime | op:subtract-yearMonthDuration-from-dateTime subtracts or negates. EventBText rejects the '-' operator, recorded on clauses 4.2.2 and 4.2.8. This clause is not given a flag in place of that formula. |
| 9.7.8 | op:subtract-dayTimeDuration-from-dateTime | op:subtract-dayTimeDuration-from-dateTime subtracts or negates. EventBText rejects the '-' operator, recorded on clauses 4.2.2 and 4.2.8. This clause is not given a flag in place of that formula. |
| 9.7.9 | op:add-yearMonthDuration-to-date | op:add-yearMonthDuration-to-date adds two values. EventBText rejects sum ≔ left+right at '+', recorded on clause 4.2.1. This clause is not given a flag in place of that formula. |
| 9.7.10 | op:add-dayTimeDuration-to-date | op:add-dayTimeDuration-to-date adds two values. EventBText rejects sum ≔ left+right at '+', recorded on clause 4.2.1. This clause is not given a flag in place of that formula. |
| 9.7.11 | op:subtract-yearMonthDuration-from-date | op:subtract-yearMonthDuration-from-date subtracts or negates. EventBText rejects the '-' operator, recorded on clauses 4.2.2 and 4.2.8. This clause is not given a flag in place of that formula. |
| 9.7.12 | op:subtract-dayTimeDuration-from-date | op:subtract-dayTimeDuration-from-date subtracts or negates. EventBText rejects the '-' operator, recorded on clauses 4.2.2 and 4.2.8. This clause is not given a flag in place of that formula. |
| 9.7.13 | op:add-dayTimeDuration-to-time | op:add-dayTimeDuration-to-time adds two values. EventBText rejects sum ≔ left+right at '+', recorded on clause 4.2.1. This clause is not given a flag in place of that formula. |
| 9.7.14 | op:subtract-dayTimeDuration-from-time | op:subtract-dayTimeDuration-from-time subtracts or negates. EventBText rejects the '-' operator, recorded on clauses 4.2.2 and 4.2.8. This clause is not given a flag in place of that formula. |
| 9.8 | Formatting dates and times | The section groups date formatting. A picture is a shape, and the formatted string is a computed value. |
| 9.8.1 | fn:format-dateTime | fn:format-dateTime returns a date, a time, or a component. It is not a flag. |
| 9.8.2 | fn:format-date | fn:format-date returns a date, a time, or a component. It is not a flag. |
| 9.8.3 | fn:format-time | fn:format-time returns a date, a time, or a component. It is not a flag. |
| 9.8.4 | The date/time formatting functions | The formatting functions apply a picture. The picture grammar is a shape. |
| 9.8.4.1 | The picture string | The picture string is a picture-string rule for dates and times. The picture is a shape, and a formatted string is a computed value, not a flag. |
| 9.8.4.2 | The Width Modifier | The Width Modifier is a picture-string rule for dates and times. The picture is a shape, and a formatted string is a computed value, not a flag. |
| 9.8.4.3 | Formatting Integer-Valued Date/Time Components | Formatting Integer-Valued Date/Time Components is a picture-string rule for dates and times. The picture is a shape, and a formatted string is a computed value, not a flag. |
| 9.8.4.4 | Formatting the Year Component | Formatting the Year Component is a picture-string rule for dates and times. The picture is a shape, and a formatted string is a computed value, not a flag. |
| 9.8.4.5 | Formatting Fractional Seconds | Formatting Fractional Seconds is a picture-string rule for dates and times. The picture is a shape, and a formatted string is a computed value, not a flag. |
| 9.8.4.6 | Formatting timezones | Formatting timezones is a picture-string rule for dates and times. The picture is a shape, and a formatted string is a computed value, not a flag. |
| 9.8.4.7 | Formatting Other Components | Formatting Other Components is a picture-string rule for dates and times. The picture is a shape, and a formatted string is a computed value, not a flag. |
| 9.8.4.8 | The language, calendar, and place arguments | The language, calendar, and place arguments is a picture-string rule for dates and times. The picture is a shape, and a formatted string is a computed value, not a flag. |
| 9.8.5 | Examples of date and time formatting | The examples illustrate formatted dates. An example is not a transition. |
| 9.9 | Parsing dates and times | The section groups IETF date parsing. The parsed value is computed and is not a flag. |
| 9.9.1 | fn:parse-ietf-date | fn:parse-ietf-date returns a date, a time, or a component. It is not a flag. |
| 10 | Functions related to QNames | The section groups QName functions. Equality of a namespace and a local name is the recorded conjunction on 10.2.1. |
| 10.1 | Functions to create a QName | The section groups QName constructors. A constructed QName is a computed value and is not a flag. |
| 10.1.1 | fn:resolve-QName | fn:resolve-QName returns a QName or a part of a QName. Equality of the two parts is the recorded conjunction on 10.2.1. This result is not a flag. |
| 10.1.2 | fn:QName | fn:QName returns a QName or a part of a QName. Equality of the two parts is the recorded conjunction on 10.2.1. This result is not a flag. |
| 10.2 | Functions and operators related to QNames | The section groups QName operators. Equality is the recorded conjunction on 10.2.1. |
| 10.2.1 | op:QName-equal | op:QName-equal compares a namespace URI and a local name. EventBText rejects the conjunction at '∧'. The sentence is recorded and is not a flag. |
| 10.2.2 | fn:prefix-from-QName | fn:prefix-from-QName returns a QName or a part of a QName. Equality of the two parts is the recorded conjunction on 10.2.1. This result is not a flag. |
| 10.2.3 | fn:local-name-from-QName | fn:local-name-from-QName returns a QName or a part of a QName. Equality of the two parts is the recorded conjunction on 10.2.1. This result is not a flag. |
| 10.2.4 | fn:namespace-uri-from-QName | fn:namespace-uri-from-QName returns a QName or a part of a QName. Equality of the two parts is the recorded conjunction on 10.2.1. This result is not a flag. |
| 10.2.5 | fn:namespace-uri-for-prefix | fn:namespace-uri-for-prefix returns a QName or a part of a QName. Equality of the two parts is the recorded conjunction on 10.2.1. This result is not a flag. |
| 10.2.6 | fn:in-scope-prefixes | fn:in-scope-prefixes returns a QName or a part of a QName. Equality of the two parts is the recorded conjunction on 10.2.1. This result is not a flag. |
| 11 | Operators on base64Binary and hexBinary | The section groups binary comparisons. A binary comparison is not individual identity and is not a flag. |
| 11.1 | Comparisons of base64Binary and hexBinary values | The comparisons of hexBinary and base64Binary values are computed booleans and are not flags. |
| 11.1.1 | op:hexBinary-equal | op:hexBinary-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 11.1.2 | op:hexBinary-less-than | op:hexBinary-less-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 11.1.3 | op:hexBinary-greater-than | op:hexBinary-greater-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 11.1.4 | op:base64Binary-equal | op:base64Binary-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 11.1.5 | op:base64Binary-less-than | op:base64Binary-less-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 11.1.6 | op:base64Binary-greater-than | op:base64Binary-greater-than compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 12 | Operators on NOTATION | The section groups NOTATION comparison. Equality of two NOTATION values is not individual identity of the signature, and it is not a flag. |
| 12.1 | op:NOTATION-equal | op:NOTATION-equal compares two values. The comparison is not individual identity of the operands, and it is not replaced by a flag. Numeric comparison is the recorded formula on 4.3.1 through 4.3.3. Boolean comparison is the machine on 7.2. |
| 13 | Functions and operators on nodes | The section groups node functions. Document order and node identity are the XPath and XDM machines and are not restated. |
| 13.1 | fn:name | fn:name returns a node or a node property. Document order and node identity are the XPath and XDM machines and are not restated. |
| 13.2 | fn:local-name | fn:local-name returns a node or a node property. Document order and node identity are the XPath and XDM machines and are not restated. |
| 13.3 | fn:namespace-uri | fn:namespace-uri returns a node or a node property. Document order and node identity are the XPath and XDM machines and are not restated. |
| 13.4 | fn:lang | fn:lang returns a node or a node property. Document order and node identity are the XPath and XDM machines and are not restated. |
| 13.5 | fn:root | fn:root returns a node or a node property. Document order and node identity are the XPath and XDM machines and are not restated. |
| 13.6 | fn:path | fn:path returns a node or a node property. Document order and node identity are the XPath and XDM machines and are not restated. |
| 13.7 | fn:has-children | fn:has-children returns a node or a node property. Document order and node identity are the XPath and XDM machines and are not restated. |
| 13.8 | fn:innermost | fn:innermost returns a node or a node property. Document order and node identity are the XPath and XDM machines and are not restated. |
| 13.9 | fn:outermost | fn:outermost returns a node or a node property. Document order and node identity are the XPath and XDM machines and are not restated. |
| 14 | Functions and operators on sequences | The section groups sequence functions. fn:empty and fn:exists are machines. Deep equality is the recorded quantifier. |
| 14.1 | General functions and operators on sequences | The section groups the general sequence functions. Emptiness and existence are the machines on 14.1.1 and 14.1.2. |
| 14.1.1 | fn:empty | EmptyCheck ends emptyTrue when the argument sequence is empty and emptyFalse when it is not. The after-values are not those of fn:exists. |
| 14.1.2 | fn:exists | ExistsCheck ends existsTrue when the argument sequence is not empty and existsFalse when it is empty. |
| 14.1.3 | fn:head | fn:head returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.1.4 | fn:tail | fn:tail returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.1.5 | fn:insert-before | fn:insert-before returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.1.6 | fn:remove | fn:remove returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.1.7 | fn:reverse | fn:reverse returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.1.8 | fn:subsequence | fn:subsequence returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.1.9 | fn:unordered | fn:unordered returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.2 | Functions that compare values in sequences | The section groups sequence comparisons. Deep equality is recorded on 14.2.3. The other comparisons are computed booleans and are not flags. |
| 14.2.1 | fn:distinct-values | fn:distinct-values returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.2.2 | fn:index-of | fn:index-of returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.2.3 | fn:deep-equal | fn:deep-equal compares items pairwise. EventBText rejects the quantifier at '∀'. The sentence is recorded and is not a flag. |
| 14.3 | Functions that test the cardinality of sequences | The section groups cardinality tests other than fn:empty and fn:exists. A count is a computed number and is not a flag. |
| 14.3.1 | fn:zero-or-one | fn:zero-or-one returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.3.2 | fn:one-or-more | fn:one-or-more returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.3.3 | fn:exactly-one | fn:exactly-one returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.4 | Aggregate functions | The section groups the aggregates. A sum or average uses the rejected arithmetic operators and is not a flag. |
| 14.4.1 | fn:count | fn:count returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.4.2 | fn:avg | fn:avg returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.4.3 | fn:max | fn:max returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.4.4 | fn:min | fn:min returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.4.5 | fn:sum | fn:sum returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.5 | Functions on node identifiers | The section groups node-identifier functions. Node identity is the XPath machine and is not restated. |
| 14.5.1 | fn:id | fn:id returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.5.2 | fn:element-with-id | fn:element-with-id returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.5.3 | fn:idref | fn:idref returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.5.4 | fn:generate-id | fn:generate-id returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.6 | Functions giving access to external information | The section groups fn:doc, fn:collection, and the environment functions. Whether fn:doc is stable is the unresolved sentence on 1.7.4. A returned document is an XDM node and is not a new machine. |
| 14.6.1 | fn:doc | fn:doc returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.6.2 | fn:doc-available | fn:doc-available returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.6.3 | fn:collection | fn:collection returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.6.4 | fn:uri-collection | fn:uri-collection returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.6.5 | fn:unparsed-text | fn:unparsed-text returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.6.6 | fn:unparsed-text-lines | fn:unparsed-text-lines returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.6.7 | fn:unparsed-text-available | fn:unparsed-text-available returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.6.8 | fn:environment-variable | fn:environment-variable returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.6.9 | fn:available-environment-variables | fn:available-environment-variables returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.7 | Parsing and serializing | The section groups parsing and serializing. The serialized form is a computed string. Serialization's own machines are not imported and are not restated. |
| 14.7.1 | fn:parse-xml | fn:parse-xml returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.7.2 | fn:parse-xml-fragment | fn:parse-xml-fragment returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 14.7.3 | fn:serialize | fn:serialize returns the result the clause describes. fn:empty and fn:exists are the machines on 14.1.1 and 14.1.2. A numeric aggregate uses the arithmetic operators recorded on 4.2. This result is not a flag. |
| 15 | Context functions | The section groups the context functions. The context item and the focus are the XPath machines and are not restated. |
| 15.1 | fn:position | fn:position reads the dynamic context. The context item and the focus are the XPath machines and are not restated. |
| 15.2 | fn:last | fn:last reads the dynamic context. The context item and the focus are the XPath machines and are not restated. |
| 15.3 | fn:current-dateTime | fn:current-dateTime reads the dynamic context. The context item and the focus are the XPath machines and are not restated. |
| 15.4 | fn:current-date | fn:current-date reads the dynamic context. The context item and the focus are the XPath machines and are not restated. |
| 15.5 | fn:current-time | fn:current-time reads the dynamic context. The context item and the focus are the XPath machines and are not restated. |
| 15.6 | fn:implicit-timezone | fn:implicit-timezone reads the dynamic context. The context item and the focus are the XPath machines and are not restated. |
| 15.7 | fn:default-collation | fn:default-collation reads the dynamic context. The context item and the focus are the XPath machines and are not restated. |
| 15.8 | fn:default-language | fn:default-language reads the dynamic context. The context item and the focus are the XPath machines and are not restated. |
| 15.9 | fn:static-base-uri | fn:static-base-uri reads the dynamic context. The context item and the focus are the XPath machines and are not restated. |
| 16 | Higher-order functions | The section groups higher-order functions. A function item is an XDM individual. Partial application is not restated from XPath, and a folded result is a computed sequence. |
| 16.1 | Functions on functions | The section groups functions about functions. Function-item identity is the unresolved sentence on 1.7.4. |
| 16.1.1 | fn:function-lookup | fn:function-lookup returns a sequence computed by applying a function, or a function item. Function-item identity is the unresolved sentence on 1.7.4. This result is not a flag. |
| 16.1.2 | fn:function-name | fn:function-name returns a sequence computed by applying a function, or a function item. Function-item identity is the unresolved sentence on 1.7.4. This result is not a flag. |
| 16.1.3 | fn:function-arity | fn:function-arity returns a sequence computed by applying a function, or a function item. Function-item identity is the unresolved sentence on 1.7.4. This result is not a flag. |
| 16.2 | Basic higher-order functions | The section groups fn:for-each, fn:filter, fn:fold-left, and their neighbors. Each result is a computed sequence and is not a flag. |
| 16.2.1 | fn:for-each | fn:for-each returns a sequence computed by applying a function, or a function item. Function-item identity is the unresolved sentence on 1.7.4. This result is not a flag. |
| 16.2.2 | fn:filter | fn:filter returns a sequence computed by applying a function, or a function item. Function-item identity is the unresolved sentence on 1.7.4. This result is not a flag. |
| 16.2.3 | fn:fold-left | fn:fold-left returns a sequence computed by applying a function, or a function item. Function-item identity is the unresolved sentence on 1.7.4. This result is not a flag. |
| 16.2.4 | fn:fold-right | fn:fold-right returns a sequence computed by applying a function, or a function item. Function-item identity is the unresolved sentence on 1.7.4. This result is not a flag. |
| 16.2.5 | fn:for-each-pair | fn:for-each-pair returns a sequence computed by applying a function, or a function item. Function-item identity is the unresolved sentence on 1.7.4. This result is not a flag. |
| 16.2.6 | fn:sort | fn:sort returns a sequence computed by applying a function, or a function item. Function-item identity is the unresolved sentence on 1.7.4. This result is not a flag. |
| 16.2.7 | fn:apply | fn:apply calls a function item. That call is the XPath 3.1 dynamic-call machine and is not restated. The result is not a second machine and not a flag. |
| 16.3 | Dynamic Loading | The section groups dynamic loading. Whether an implementation loads a location is implementation-defined, so there is no single after-state. |
| 16.3.1 | fn:load-xquery-module | fn:load-xquery-module returns a sequence computed by applying a function, or a function item. Function-item identity is the unresolved sentence on 1.7.4. This result is not a flag. |
| 16.3.2 | fn:transform | fn:transform returns a sequence computed by applying a function, or a function item. Function-item identity is the unresolved sentence on 1.7.4. This result is not a flag. |
| 17 | Maps and Arrays | The section groups maps and arrays. map:get and array:get are recorded. The other results are computed collections and are not flags. |
| 17.1 | Functions that Operate on Maps | The section groups map functions. Lookup is the recorded mapGet() formula. The other map results are computed and are not flags. |
| 17.1.1 | op:same-key | op:same-key returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.1.2 | map:merge | map:merge returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.1.3 | map:size | map:size returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.1.4 | map:keys | map:keys returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.1.5 | map:contains | map:contains returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.1.6 | map:get | map:get looks up one entry. EventBText rejects mapGet() as an unknown operator. The sentence is recorded and is not a flag. |
| 17.1.7 | map:find | map:find returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.1.8 | map:put | map:put returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.1.9 | map:entry | map:entry returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.1.10 | map:remove | map:remove returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.1.11 | map:for-each | map:for-each returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.2 | Other Operations on Maps | The section groups further map operations. Each result is a computed map and is not a flag. |
| 17.3 | Functions that Operate on Arrays | The section groups array functions. Lookup is the recorded arrayGet() formula. The other array results are computed and are not flags. |
| 17.3.1 | array:size | array:size returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.2 | array:get | array:get looks up one member. EventBText rejects arrayGet() as an unknown operator. The sentence is recorded and is not a flag. |
| 17.3.3 | array:put | array:put returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.4 | array:append | array:append returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.5 | array:subarray | array:subarray returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.6 | array:remove | array:remove returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.7 | array:insert-before | array:insert-before returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.8 | array:head | array:head returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.9 | array:tail | array:tail returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.10 | array:reverse | array:reverse returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.11 | array:join | array:join returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.12 | array:for-each | array:for-each returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.13 | array:filter | array:filter returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.14 | array:fold-left | array:fold-left returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.15 | array:fold-right | array:fold-right returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.16 | array:for-each-pair | array:for-each-pair returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.17 | array:sort | array:sort returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.3.18 | array:flatten | array:flatten returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.4 | Conversion to and from JSON | The section groups JSON conversion. The XML representation is a shape of co-existing nodes, and the converted value is computed. |
| 17.4.1 | Representing JSON using maps and arrays | The clause classifies how JSON objects and arrays correspond to maps and arrays. The correspondence is not a phase. |
| 17.4.2 | XML Representation of JSON | The XML representation of JSON is a shape. The elements co-exist, so there is no phase. |
| 17.5 | Functions on JSON Data | The section groups fn:parse-json and fn:json-to-xml. The result is a computed value and is not a flag. |
| 17.5.1 | fn:parse-json | fn:parse-json returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.5.2 | fn:json-doc | fn:json-doc returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.5.3 | fn:json-to-xml | fn:json-to-xml returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 17.5.4 | fn:xml-to-json | fn:xml-to-json returns a map, an array, or an entry. Lookup is recorded on 17.1.6 and 17.3.2. This result is not a flag. |
| 18 | Constructor functions | Constructor functions have the same value as the corresponding cast and stay distinct from fo31:Cast. The conversion is the recorded cast() rejection. No constructor is identified with the cast. |
| 18.1 | Constructor functions for XML Schema built-in atomic types | Each built-in atomic constructor has the value of the corresponding cast. That value is the recorded cast() rejection, not a flag. |
| 18.2 | Constructor functions for xs:QName and xs:NOTATION | The QName and NOTATION constructors are not casts of an arbitrary atomic value. A constructed name is a computed value and is not a flag. |
| 18.3 | Constructor functions for XML Schema built-in list types | A list constructor builds a sequence of the item type. The sequence is a computed value and is not a flag. |
| 18.4 | Constructor functions for XML Schema built-in union types | A union constructor selects a member type and casts to it. The cast value is the recorded formula, and the member type is a classification. |
| 18.5 | Constructor functions for user-defined types | A user-defined constructor casts to the named type. The cast value is the recorded formula. There is no constructor individual for anySimpleType, anyAtomicType, or NOTATION beyond the clauses that say so. |
| 19 | Casting | CastTypeError is fo31:Cast. empty_required ends typeError when the operand is empty and the target does not allow empty. The empty optional operand is the XPath 3.1 cast-empty machine and is not restated. A successful conversion is recorded because EventBText rejects cast(). A literal that may be reported as a static error is recorded as unresolved. |
| 19.1 | Casting from primitive types to primitive types | unsupported ends typeError when the source and target pair is not supported. A table cell marked M is recorded as unresolved. The converted value is the recorded cast() rejection, not a flag. |
| 19.1.1 | Casting to xs:string and xs:untypedAtomic | Casting to string or untypedAtomic produces a lexical value. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The value is not a flag. |
| 19.1.2 | Casting to numeric types | Casting to a numeric type produces a number. The conversion is the recorded cast() rejection. Overflow of a decimal cast is decimal_overflow. |
| 19.1.2.1 | Casting to xs:float | Casting to xs:float states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.1.2.2 | Casting to xs:double | Casting to xs:double states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.1.2.3 | Casting to xs:decimal | Casting to xs:decimal states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.1.2.4 | Casting to xs:integer | Casting to xs:integer states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.1.3 | Casting to duration types | Casting to duration types states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.1.4 | Casting to date and time types | Casting to date and time types states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.1.5 | Casting to xs:boolean | Casting to xs:boolean states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.1.6 | Casting to xs:base64Binary and xs:hexBinary | Casting to xs:base64Binary and xs:hexBinary states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.1.7 | Casting to xs:anyURI | Casting to xs:anyURI states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.1.8 | Casting to xs:QName and xs:NOTATION | Casting to xs:QName and xs:NOTATION states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.1.9 | Casting to xs:ENTITY | Casting to xs:ENTITY states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.2 | Casting from xs:string and xs:untypedAtomic | Casting from a string uses the lexical rules of the target. The conversion is the recorded cast() rejection and is not a flag. |
| 19.3 | Casting involving non-primitive types | Casting through derived, union, and list types follows the primitive cast. The conversion is the recorded formula. The hierarchy is a classification. |
| 19.3.1 | Casting to derived types | Casting to derived types states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.3.2 | Casting from derived types to parent types | Casting from derived types to parent types states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.3.3 | Casting within a branch of the type hierarchy | Casting within a branch of the type hierarchy states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.3.4 | Casting across the type hierarchy | Casting across the type hierarchy states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.3.5 | Casting to union types | Casting to union types states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| 19.3.6 | Casting to list types | Casting to list types states the conversion for one family of targets. EventBText rejects cast(), recorded on clause 19. An unsupported pair is the unsupported event. The converted value is not a flag. |
| A | References | The appendix lists references. A citation is not a transition, and it adds no import. |
| A.1 | Normative references | Normative references are citations. They are not transitions and they add no import. |
| A.2 | Non-normative references | Non-normative references are citations. They are not transitions. |
| B | Error summary | The error summary lists codes. An error code is not a passage, so this appendix has no coverage row and no machine. |
| C | Schemas | The appendix publishes schemas. A schema document is not a transition. |
| C.1 | Schema for the result of   fn:analyze-string | The schema for fn:analyze-string classifies the result elements. The elements co-exist, so there is no phase. |
| C.2 | Schema for the result of   fn:json-to-xml | The schema for fn:json-to-xml classifies the result elements. The elements co-exist, so there is no phase. |
| D | Other Functions (Non-Normative) | Other Functions (Non-Normative) is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.1 | XPath Functions Defined in Other W3C Recommendations | XPath Functions Defined in Other W3C Recommendations is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.1.1 | Functions Defined in XSLT | Functions Defined in XSLT is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.1.2 | Functions Defined in XForms | Functions Defined in XForms is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.1.3 | Function Defined in XQuery Update 1.0 | Function Defined in XQuery Update 1.0 is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.2 | Functions Defined by Community Groups | Functions Defined by Community Groups is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.3 | The FunctX Library | The FunctX Library is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4 | Illustrative user-written functions | Illustrative user-written functions is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.1 | eg:if-empty | eg:if-empty is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.1.1 | eg:if-empty | eg:if-empty is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.1.2 | eg:if-absent | eg:if-absent is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.2 | Union, intersection and difference on sequences of values | Union, intersection and difference on sequences of values is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.2.1 | eg:value-union | eg:value-union is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.2.2 | eg:value-intersect | eg:value-intersect is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.2.3 | eg:value-except | eg:value-except is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.3 | eg:index-of-node | eg:index-of-node is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.4 | eg:string-pad | eg:string-pad is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.5 | eg:distinct-nodes-stable | eg:distinct-nodes-stable is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.6 | Finding minima and maxima | Finding minima and maxima is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.6.1 | eg:highest | eg:highest is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| D.4.6.2 | eg:lowest | eg:lowest is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| E | Checklist of implementation-defined features (Non-Normative) | Checklist of implementation-defined features (Non-Normative) is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| F | Changes since version 3.0 (Non-Normative) | Changes since version 3.0 (Non-Normative) is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| F.1 | Substantive changes | Substantive changes is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| F.2 | Editorial and procedural changes | Editorial and procedural changes is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| F.3 | Changes since the Candidate Recommendation of 18 December 2014 | Changes since the Candidate Recommendation of 18 December 2014 is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| F.4 | Changes since the Candidate Recommendation of 13 December 2016 | Changes since the Candidate Recommendation of 13 December 2016 is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| F.5 | Changes since the Proposed Recommendation of 17 January 2017 | Changes since the Proposed Recommendation of 17 January 2017 is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
| G | Compatibility with Previous Versions (Non-Normative) | Compatibility with Previous Versions (Non-Normative) is non-normative. It states no behavioral transition of this recommendation, so no machine is added. |
