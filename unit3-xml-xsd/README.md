# Unit 3: Create and Validate an XML Document Using XML Schema (XSD)

## Aim
To create an XML document (`student.xml`), define its structure and data types using an XML Schema (`student.xsd`), and validate the XML against the XSD.

## Theory (Key Points)
- **XML (eXtensible Markup Language):** Stores and transports structured data in human- and machine-readable tag-based format.
- **XSD (XML Schema Definition):** Defines the legal building blocks of an XML document — elements, attributes, order (`xs:sequence`), cardinality, and strong data types (`xs:string`, `xs:integer`, etc.).
- **Why XSD over DTD:** XSD is written in XML syntax, supports namespaces, and provides built-in data types.
- **Validation:** Ensures the XML document is both *well-formed* (syntax) and *valid* (conforms to XSD rules).

## Procedure
1. Create `student.xsd` with root element `<xs:schema>` and define `<student>` containing `rollNo` (`xs:integer`), `name` (`xs:string`), and `branch` (`xs:string`).
2. Create `student.xml` and link it to `student.xsd` using `xsi:noNamespaceSchemaLocation`.
3. Validate `student.xml` against `student.xsd` using Java's built-in `javax.xml.validation.SchemaFactory` (`ValidateXML.java`):
   ```bash
   javac ValidateXML.java && java ValidateXML
   ```

## Example
- **Valid Input (`student.xml`):** `<rollNo>101</rollNo>` → Output: `XML is valid against XSD.`
- **Invalid Input:** `<rollNo>abc</rollNo>` → Throws `SAXParseException` because `abc` is not an `xs:integer`.

## Conclusion
An XML document was successfully created and validated against an XSD schema, ensuring structural and data-type correctness.
