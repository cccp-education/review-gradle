package review

import org.gradle.api.model.ObjectFactory
import org.gradle.api.provider.Property
import javax.inject.Inject

public abstract class ReviewExtension @Inject constructor(objects: ObjectFactory) {
    public val prNumber: Property<Int> = objects.property(Int::class.java).convention(0)
    public val repo: Property<String> = objects.property(String::class.java).convention("")
    public val llmModel: Property<String> = objects.property(String::class.java).convention("gpt-oss:120b-cloud")
}
