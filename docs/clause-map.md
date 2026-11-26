# Functions and Operators 3.1

Pinned edition: XPath and XQuery Functions and Operators 3.1, W3C Recommendation 21 March 2017, `https://www.w3.org/TR/2017/REC-xpath-functions-31-20170321/`.

Ontology IRI: `https://hiltonroscoe.com/ns/gufo/xpath-functions#`. Prefix: `fo31`.

This ontology owns function and operator signatures. A user-callable signature is an individual of `fo31:FunctionSignature` and of `xdm:FunctionItem`. `xdm:FunctionItem` is not redeclared. An operator signature is an individual of `fo31:OperatorSignature`. The `op` prefix has no namespace, so an operator individual is not a function item.

Bodies, operator tables, casting tables, picture strings, regular expressions, the Unicode Collation Algorithm, and IEEE 754 edge cases stay recorded. There is not one class per operator. `fo31:fnDeepEqual` is the individual for `fn:deep-equal`. Pairwise comparison is not an OWL axiom.

The spine imports `http://purl.org/nemo/gufo#`, `https://hiltonroscoe.com/ns/gufo/markup#`, `https://hiltonroscoe.com/ns/gufo/xpath31#`, and `https://hiltonroscoe.com/ns/gufo/xdm#`. XML 1.0, XML 1.1, and XPath 1.0 are cited and are not imported. `fo31:FunctionAndOperatorLibrary` uses `markup:alignsWith` toward `xpath:FunctionLibrary`.

Numbered sections: 440. Leaves: 358. Signature individuals: 262 (fn 155, op 65, math 14, map 10, array 18). Normative bibliography entries: 35.

## Classes

| Class | Particular | Where it comes from |
| --- | --- | --- |
| `FunctionsAndOperatorsRecommendation` | object, SubKind of `markup:Recommendation` | 1.1 |
| `FunctionAndOperatorLibrary` | abstract individual | 1.1 |
| `Signature` | abstract individual | 1.4 |
| `FunctionSignature` | abstract individual, subclass of `xdm:FunctionItem` | 1.3 |
| `OperatorSignature` | abstract individual, not a function item | 1.3 |
| `NamespaceBinding` | abstract individual | 1.2 |
| `FunctionOption` | abstract individual | 1.5 |
| `ExecutionScope`, context, focus, and determinism classes | abstract individual | 1.7.4, recorded |
| `Collation`, `UnicodeCollation` | abstract individual | 5.3, algorithm recorded |
| `DecimalFormat` | abstract individual | 4.7.1 |
| `RegularExpression` | abstract individual | 5.6, match recorded |
| `FunctionContract` | abstract individual | 1.4 |
| `FunctionFailure` | situation, subclass of `xpath31:DynamicError` | 3.1, codes recorded |
| `FunctionApplication` | event | a call of one signature |
| `Cast` | event | 19, table recorded |
| `ConstructorFunction` | abstract individual, function item | 18, per-type constructors recorded |
| `Accessor` | abstract individual, subclass of `FunctionSignature` | section 2 |
| `ArrayFunction` | abstract individual, subclass of `FunctionSignature` | section 17.3 |
| `BinaryOperator` | abstract individual, subclass of `OperatorSignature` | section 11 |
| `BooleanFunction` | abstract individual, subclass of `FunctionSignature` | section 7 |
| `BooleanOperator` | abstract individual, subclass of `OperatorSignature` | section 7 |
| `ConstructorFunction` | abstract individual, subclass of `FunctionSignature` | section 18 |
| `ContextFunction` | abstract individual, subclass of `ContextDependentFunction` | section 15 |
| `DateTimeFunction` | abstract individual, subclass of `FunctionSignature` | section 9 |
| `DateTimeOperator` | abstract individual, subclass of `OperatorSignature` | section 9 |
| `DurationFunction` | abstract individual, subclass of `FunctionSignature` | section 8 |
| `DurationOperator` | abstract individual, subclass of `OperatorSignature` | section 8 |
| `HigherOrderFunction` | abstract individual, subclass of `FunctionSignature` | section 16 |
| `JsonFunction` | abstract individual, subclass of `FunctionSignature` | section 17 |
| `MapFunction` | abstract individual, subclass of `FunctionSignature` | section 17.1 |
| `MathFunction` | abstract individual, subclass of `NumericFunction` | section 4.8 |
| `NodeFunction` | abstract individual, subclass of `FunctionSignature` | section 13 |
| `NotationOperator` | abstract individual, subclass of `OperatorSignature` | section 12 |
| `NumericFunction` | abstract individual, subclass of `FunctionSignature` | section 4 |
| `NumericOperator` | abstract individual, subclass of `OperatorSignature` | section 4 |
| `QNameFunction` | abstract individual, subclass of `FunctionSignature` | section 10 |
| `QNameOperator` | abstract individual, subclass of `OperatorSignature` | section 10 |
| `SequenceFunction` | abstract individual, subclass of `FunctionSignature` | section 14 |
| `StringFunction` | abstract individual, subclass of `FunctionSignature` | section 5 |
| `UriFunction` | abstract individual, subclass of `FunctionSignature` | section 6 |

## Individuals

Each heading whose title is a `fn:`, `op:`, `math:`, `map:`, or `array:` name is one individual. The local name is the prefix plus the camel-case of the hyphenated rest. Arity forms of one name are the same individual. Appendix D example functions are not signatures of this library.

`fo31:functionLibrary` catalogues every signature. `fo31:fnAbs` is deterministic and context-independent. `fo31:fnPosition` and `fo31:fnLast` are focus-dependent. `fo31:fnRandomNumberGenerator` is nondeterministic.

Named collations: `fo31:codepointCollation` and `fo31:htmlAsciiCaseInsensitiveCollation`.

## Coverage

Clauses 1.1 through 1.5, 4.7.1, and 5.3.1 are encoded when they are leaves. Signature leaves are recorded on the individual. Limits and precision in 9.1.1 and 9.7.1 are numeric limits and not applicable. Appendices D through G are non-normative and recorded.
