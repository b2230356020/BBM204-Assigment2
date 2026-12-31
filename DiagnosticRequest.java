import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.util.*;

/**
 * DiagnosticRequest
 *
 * Parses diagnostic_requests.xml and exposes:
 *   - single_target : the test ID for top-down patient burden analysis (Step 3)
 *   - all_targets   : list of test IDs for bottom-up hospital cost analysis (Step 4)
 *
 * XML structure:
 *   <requests>
 *     <single_target ref="overall_health"/>
 *     <all_targets>
 *       <target ref="overall_health"/>
 *       <target ref="cardiovascular_risk"/>
 *     </all_targets>
 *   </requests>
 *
 */
public class DiagnosticRequest {

    private String       singleTarget;
    private List<String> allTargets;

    private DiagnosticRequest() {}

    /**
     * Parses the given XML file and returns a populated DiagnosticRequest.
     *
     * @param filePath path to diagnostic_requests.xml
     * @return populated DiagnosticRequest
     */
    public static DiagnosticRequest loadFromXML(String filePath) {
        DiagnosticRequest req = new DiagnosticRequest();
        req.allTargets = new ArrayList<>();

        /** TODO: Parse the given XML file
        *  return a populated DiagnosticRequest
        *  set singleTarget and allTargets
        */

        try {
            java.io.File xmlFile = new java.io.File(filePath);
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            Document doc = builder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList singleTargetList = doc.getElementsByTagName("single_target");
            for (int i = 0; i < singleTargetList.getLength(); i++) {
                Node singleTarget = singleTargetList.item(i);

                if (singleTarget.getNodeType() == Node.ELEMENT_NODE) {
                    Element singleTargetElement = (Element) singleTarget;
                    req.singleTarget = singleTargetElement.getAttribute("ref");
                }
            }

            NodeList targetList = doc.getElementsByTagName("target");
            for (int j = 0; j < targetList.getLength(); j++) {
                Node target = targetList.item(j);

                if (target.getNodeType() == Node.ELEMENT_NODE) {
                    Element targetElement = (Element) target;
                    req.allTargets.add(targetElement.getAttribute("ref"));
                }
            }

        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }

        return req;
    }

    /** Returns the single target test ID for top-down analysis. */
    public String getSingleTarget() {
        return singleTarget;
    }

    /** Returns the list of target test IDs for bottom-up analysis. */
    public List<String> getAllTargets() {
        return Collections.unmodifiableList(allTargets);
    }
}
