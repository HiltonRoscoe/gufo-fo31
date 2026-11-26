package com.hiltonroscoe.gufo.fo31;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.ReferenceAudit;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import com.hiltonroscoe.gufo.harness.html.ProvisionExtractor;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Functions and Operators 3.1. The spine declares no domain class.
 * Signatures are individuals. The catalog {@code cq/foundational-cq.ttl} is the question list.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xpath-functions#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String XPATH31 = "https://hiltonroscoe.com/ns/gufo/xpath31#";
    private static final String XDM = "https://hiltonroscoe.com/ns/gufo/xdm#";
    private static final String INFOSET = "https://hiltonroscoe.com/ns/gufo/infoset#";
    private static final String XSDDT = "https://hiltonroscoe.com/ns/gufo/xsddt#";
    private static final String CITED = "https://hiltonroscoe.com/ns/gufo/citation#citedEdition";
    private static final String MODELED = "https://hiltonroscoe.com/ns/gufo/citation#modeledEdition";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern LEAF = Pattern.compile("isLeaf(?:\\s*>)?\\s+true");
    private static final Pattern SIGNATURE_CLASS = Pattern.compile(
            "fo31:(?:fn|op|math|map|array)[A-Z][A-Za-z0-9]*\\s+a\\s+owl:Class");
    private static final ProvisionExtractor.Conformance CONFORMANCE =
            "iso".equals("w3c")
                    ? ProvisionExtractor.Conformance.ISO
                    : ProvisionExtractor.Conformance.RFC_2119;

    @Test
    void spinePassesTheGlobalGate() throws Exception {
        var reasoned = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/library.ttl"),
                ROOT.resolve("ontology/signatures.ttl"),
                ROOT.resolve("ontology/library-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        var recorded = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/library.ttl"),
                ROOT.resolve("ontology/signatures.ttl"),
                ROOT.resolve("ontology/library-abox.ttl"),
                ROOT.resolve("ontology/alignment.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"),
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                ROOT.resolve("ontology/references.ttl"),
                ROOT.resolve("cq/foundational-cq.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", recorded));
        assertEquals(0, domainClassCount(List.of(ROOT.resolve("ontology/foundational.ttl"))));
        int libraryClasses = domainClassCount(List.of(ROOT.resolve("ontology/library.ttl")));
        assertTrue(libraryClasses > 20 && libraryClasses < 70, "library classes " + libraryClasses);
        assertEquals(0, domainClassCount(List.of(ROOT.resolve("ontology/signatures.ttl"))));

        var support = List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, sibling("gufo-markup", "ontology/foundational.ttl")),
                new SupportOntology(XPATH31, sibling("gufo-xpath31", "ontology/language.ttl")),
                new SupportOntology(XPATH31 + "language", sibling("gufo-xpath31", "ontology/language.ttl")),
                new SupportOntology(XDM, sibling("gufo-xdm31", "ontology/data-model.ttl")),
                new SupportOntology(XDM + "data-model", sibling("gufo-xdm31", "ontology/data-model.ttl")),
                new SupportOntology(INFOSET, sibling("gufo-infoset", "ontology/foundational.ttl")),
                new SupportOntology(INFOSET + "information-items", sibling("gufo-infoset", "ontology/information-items.ttl")),
                new SupportOntology(XSDDT, sibling("gufo-xsd11-datatypes", "ontology/foundational.ttl")),
                new SupportOntology(XSDDT + "values", sibling("gufo-xsd11-datatypes", "ontology/values.ttl")));

        for (Path file : recorded) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            assertFalse(text.contains("owl:sameAs"), file.toString());
            assertFalse(text.contains("w3id.org"), file.toString());
            assertFalse(text.contains("fo31:FunctionItem"), file.toString());
            assertFalse(SIGNATURE_CLASS.matcher(text).find(), file.toString());
            for (String iri : List.of(
                    "https://hiltonroscoe.com/ns/gufo/xml#",
                    "https://hiltonroscoe.com/ns/gufo/xml11#",
                    "https://hiltonroscoe.com/ns/gufo/xmlns#",
                    "https://hiltonroscoe.com/ns/gufo/xmlns11#",
                    "https://hiltonroscoe.com/ns/gufo/xpath10#",
                    "https://hiltonroscoe.com/ns/gufo/xsddt#",
                    "https://hiltonroscoe.com/ns/gufo/xsddt#values",
                    "https://hiltonroscoe.com/ns/gufo/infoset#",
                    "https://hiltonroscoe.com/ns/gufo/infoset#information-items",
                    "https://hiltonroscoe.com/ns/gufo/serialization#",
                    "https://hiltonroscoe.com/ns/gufo/grove#",
                    "https://hiltonroscoe.com/ns/gufo/coverage#")) {
                assertFalse(importsExact(text, iri), file + " imports " + iri);
            }
        }
        String joined = Files.readString(ROOT.resolve("ontology/signatures.ttl"), StandardCharsets.UTF_8);
        assertTrue(joined.contains("fo31:fnDeepEqual a fo31:SequenceFunction"), joined);
        assertTrue(joined.contains("fo31:opNumericAdd a fo31:NumericOperator"), joined);
        assertFalse(joined.contains("xdm:FunctionItem a owl:Class"), joined);
        String coverage = Files.readString(ROOT.resolve("ontology/coverage.ttl"), StandardCharsets.UTF_8);
        assertTrue(coverage.contains("fo31:fnDeepEqual"), coverage);

        var editionViolations = ReferenceAudit.check(NS, recorded, support);
        assertTrue(editionViolations.isEmpty(), editionViolations.toString());

        Model references = ModelFactory.createDefaultModel();
        references.read(ROOT.resolve("ontology/references.ttl").toUri().toString(), "TTL");
        assertEqualEditions(references, NS + "ref-functions-31", NS,
                "XPath and XQuery Functions and Operators 3.1, 21 March 2017");
        assertEqualEditions(references, NS + "ref-xpath-31", XPATH31,
                "XML Path Language (XPath) 3.1, 21 March 2017");
        assertEqualEditions(references, NS + "ref-xpath-datamodel-31", XDM,
                "XQuery and XPath Data Model (XDM) 3.1, 21 March 2017");
        assertFalse(literal(references, NS + "ref-xpath", CITED)
                .equals(literal(references, NS + "ref-xpath", MODELED)));

        String spineText = Files.readString(ROOT.resolve("ontology/foundational.ttl"), StandardCharsets.UTF_8);
        assertTrue(importsExact(spineText, "http://purl.org/nemo/gufo#"), spineText);
        assertTrue(importsExact(spineText, MARKUP), spineText);
        assertTrue(importsExact(spineText, XPATH31), spineText);
        assertTrue(importsExact(spineText, XDM), spineText);

        var editions = editionFiles();
        String clauses = Files.readString(ROOT.resolve("ontology/clauses.ttl"), StandardCharsets.UTF_8);
        if (LEAF.matcher(clauses).find()) {
            assertFalse(editions.isEmpty(), "a clause leaf requires a pinned edition in references/");
        }
        String manifest = editionManifest(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/extracted-manifest.txt")), manifest,
                "ontology/extracted-manifest.txt");
        String provisions = provisionsTable(editions);
        assertEquals(readIfExists(ROOT.resolve("ontology/provisions.tsv")), provisions,
                "ontology/provisions.tsv");

        var catalog = ROOT.resolve("cq/foundational-cq.ttl");
        var cqs = CqCatalog.read(catalog);
        var ids = cqs.stream().map(CqSpec::id).toList();
        for (String id : List.of(
                "imports-gufo",
                "imports-markup",
                "imports-xpath31",
                "imports-xdm",
                "abs-is-function-item",
                "operator-not-function-item",
                "library-defines-abs",
                "call-uses-xpath-function-call",
                "deep-equal-is-a-signature",
                "application-is-an-event",
                "failure-is-a-dynamic-error",
                "library-aligns-with-xpath10",
                "signature-disjoint-node",
                "operator-disjoint-function",
                "application-disjoint-signature",
                "probe-signature-not-node",
                "probe-operator-not-function")) {
            assertTrue(ids.contains(id), ids.toString());
        }
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        var coverageSpec = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, reasoned, support, List.of(Bundled.gufoShapes()), cqs, coverageSpec);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static void assertEqualEditions(Model model, String citation, String ontology, String edition) {
        assertEquals(edition, literal(model, citation, CITED), citation);
        assertEquals(edition, literal(model, citation, MODELED), citation);
        assertEquals(edition, literal(model, ontology, MODELED), ontology);
    }

    private static String literal(Model model, String subject, String property) {
        var statement = model.getResource(subject).getProperty(model.createProperty(property));
        assertTrue(statement != null && statement.getObject().isLiteral(), subject + " " + property);
        return statement.getString();
    }

    private static boolean importsExact(String turtle, String iri) {
        String token = "owl:imports";
        int from = 0;
        while (from < turtle.length()) {
            int at = turtle.indexOf(token, from);
            if (at < 0) {
                return false;
            }
            int i = at + token.length();
            while (i < turtle.length()) {
                char c = turtle.charAt(i);
                if (c == '<') {
                    int end = turtle.indexOf('>', i);
                    if (end < 0) {
                        return false;
                    }
                    if (turtle.substring(i + 1, end).equals(iri)) {
                        return true;
                    }
                    i = end + 1;
                    continue;
                }
                if (c == ';' || c == '.') {
                    break;
                }
                i++;
            }
            from = Math.max(i, at + token.length()) + 1;
        }
        return false;
    }

    private static Path sibling(String name, String relative) {
        String configured = System.getProperty("gufo.sibling.root", "..");
        Path path = Path.of(configured).resolve(name).resolve(relative);
        if (!path.isAbsolute()) {
            path = ROOT.resolve(path);
        }
        path = path.normalize();
        assertTrue(Files.isRegularFile(path), "sibling ontology is required and was not found: " + path);
        return path;
    }

    private static int domainClassCount(List<Path> files) {
        int count = 0;
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    count++;
                }
            }
        }
        return count;
    }

    private static List<Path> editionFiles() throws Exception {
        Path references = ROOT.resolve("references");
        if (!Files.isDirectory(references)) {
            return List.of();
        }
        try (var walk = Files.walk(references)) {
            return walk.filter(Files::isRegularFile)
                    .filter(FoundationalGateTest::isEdition)
                    .sorted()
                    .toList();
        }
    }

    private static boolean isEdition(Path file) {
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".html")
                || name.endsWith(".htm")
                || name.endsWith(".xhtml")
                || name.endsWith(".xml")
                || name.endsWith(".txt");
    }

    private static String editionManifest(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            var manifest = extract(file);
            out.append("FILE ").append(ROOT.relativize(file).toString().replace('\\', '/')).append('\n');
            out.append("SECTIONS\n");
            for (var section : manifest.sections()) {
                out.append(section.id()).append('\t')
                        .append(section.parentId() == null ? "" : section.parentId()).append('\t')
                        .append(oneLine(section.title())).append('\n');
            }
            out.append("PRODUCTIONS\n");
            for (var production : manifest.productions()) {
                out.append(production.id()).append('\t')
                        .append(production.name()).append('\t')
                        .append(production.sectionId()).append('\n');
            }
            out.append("PROVISIONS\n");
            out.append(ProvisionExtractor.requirementsTable(manifest));
        }
        return out.toString();
    }

    private static String provisionsTable(List<Path> editions) throws Exception {
        var out = new StringBuilder();
        for (Path file : editions) {
            out.append(ProvisionExtractor.requirementsTable(extract(file)));
        }
        return out.toString();
    }

    private static ProvisionExtractor.Manifest extract(Path file) throws Exception {
        String text = Files.readString(file, StandardCharsets.UTF_8);
        String name = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if (name.endsWith(".txt")) {
            return ProvisionExtractor.extractText(text, CONFORMANCE);
        }
        return ProvisionExtractor.extractHtml(text, CONFORMANCE);
    }

    private static String oneLine(String text) {
        return text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }

    private static String readIfExists(Path file) throws Exception {
        if (!Files.isRegularFile(file)) {
            return "";
        }
        return Files.readString(file, StandardCharsets.UTF_8);
    }
}
