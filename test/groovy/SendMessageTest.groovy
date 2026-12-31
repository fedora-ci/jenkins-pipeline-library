import org.junit.*
import com.lesfurets.jenkins.unit.*
import static groovy.test.GroovyAssert.*


class SendMessageTest extends BasePipelineTest {

    def sendMessage

    @Before
    void setUp() {
        super.setUp()
        binding.setVariable('env', [_PIPELINE_LIBRARY_TOPICS_MAPPING: '{"koji-build": {"test": {}}}'])
        helper.registerAllowedMethod('error', [String], { message -> throw new IllegalArgumentException(message) })
        sendMessage = helper.loadScript('vars/sendMessage.groovy', binding)
    }

    @Test
    void testUnknownMessageType() {
        def e = shouldFail(IllegalArgumentException) {
            sendMessage.call(type: 'finished', artifactId: 'koji-build:123456')
        }
        assertEquals 'Unknown message type: finished', e.message
    }

    @Test
    void testArtifactTypeWithoutTopic() {
        def e = shouldFail(IllegalArgumentException) {
            sendMessage.call(type: 'queued', artifactId: 'brew-build:123456')
        }
        assertTrue e.message.startsWith('Unable to determine the topic for the brew-build artifact type')
    }
}
