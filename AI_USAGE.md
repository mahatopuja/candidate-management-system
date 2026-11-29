# AI-Assisted Development Notes

## Where AI Was Used

AI was used in the following parts of development:

- Initial project scaffolding proposal (stack and folder structure)
- Boilerplate generation for controller/service/repository/entity classes
- Drafting validation and exception-handling patterns
- Drafting integration test skeletons
- Drafting technical and run documentation templates

## How AI Was Used

AI was used as a coding assistant to accelerate repetitive implementation tasks and provide options for architecture and API style. I prompted AI with the assignment requirements and then iteratively refined outputs to match a layered architecture, REST semantics, and robust validation/error handling.

## How AI Output Was Validated

Validation steps:

- Reviewed generated code for correctness and alignment with requirements
- Cross-checked API behavior and HTTP status mappings
- Ensured data model supports required operations and filtering
- Verified for compile/diagnostic issues in the editor
- Added and reviewed automated integration tests for key scenarios

## What Was Changed from AI-Generated Output

The following manual changes/refinements were made:

- Tightened request validation rules and error messages
- Added duplicate-email conflict handling as explicit domain rule
- Added search-range guard (`minExperience <= maxExperience`)
- Improved API error response structure for consistent output
- Expanded tests to cover CRUD, filtering, and invalid input scenarios
- Added explicit scalability evolution plan in technical design doc

## AI Recommendations Not Followed (and Why)

Some AI suggestions were intentionally not adopted:

- **Not using an external search engine now**: AI suggested adding Elasticsearch immediately, but this was deferred to keep the assignment implementation simple and focused while still documenting a growth path.
- **Not over-engineering with microservices**: AI suggested early decomposition into services. Rejected because current scope is a single bounded context and a modular monolith is more maintainable at this stage.
- **Not introducing many third-party mapping/query libraries**: AI suggested additional libraries for mapping and query DSLs. Rejected to reduce complexity and keep the code easier to evaluate and explain.

## Summary

AI accelerated development and documentation, but all generated output was reviewed, adjusted, and validated against assignment requirements and engineering trade-offs.
