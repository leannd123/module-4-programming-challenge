/**
 * One customer service request.
 * A record is a short way to write a class that just holds data.
 * Both fields must be filled in, or the request is rejected.
 */
public record ServiceRequest(String id, String description) {

    public ServiceRequest {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Request ID is required.");
        }

        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description is required.");
        }
    }
}
