import org.junit.*
import com.lesfurets.jenkins.unit.*
import static groovy.test.GroovyAssert.*


class GetGatingRequirementsTest extends BasePipelineTest {

    def getGatingRequirements

    @Before
    void setUp() {
        super.setUp()
        binding.setVariable('env', [:])
        helper.registerAllowedMethod('error', [String], { message -> throw new IllegalArgumentException(message) })
        getGatingRequirements = helper.loadScript('vars/getGatingRequirements.groovy', binding)
    }

    @Test
    void testUnsupportedArtifactType() {
        def e = shouldFail(IllegalArgumentException) {
            getGatingRequirements.call(artifactId: 'fedora-update:123456')
        }
        assertTrue e.message.startsWith('Unsupported artifact type: fedora-update')
    }
}
