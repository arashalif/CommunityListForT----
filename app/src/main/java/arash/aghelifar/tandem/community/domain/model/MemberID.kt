package arash.aghelifar.tandem.community.domain.model

// Kotlin value class for MemberId to avoid treating every ID as a raw String.
@JvmInline
value class MemberId(val value: Long) {
    init {
        require(value > 0) {
            "MemberId must be greater than zero"
        }
    }
}