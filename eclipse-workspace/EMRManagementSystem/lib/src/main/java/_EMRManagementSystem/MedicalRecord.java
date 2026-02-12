package _EMRManagementSystem;

import com.owlike.genson.annotation.JsonProperty;
import org.hyperledger.fabric.contract.annotation.DataType;
import org.hyperledger.fabric.contract.annotation.Property;
import java.util.Objects;

@DataType()
public final class MedicalRecord {

 @Property()
 private final String recordId;

 @Property()
 private final String patientName;

 @Property()
 private final String diagnosis;

 @Property()
 private final String treatment;

 @Property()
 private final String doctor;

 @Property()
 private final String visitDate;

 public String getRecordId() {
  return recordId;
 }

 public String getPatientName() {
  return patientName;
 }

 public String getDiagnosis() {
  return diagnosis;
 }

 public String getTreatment() {
  return treatment;
 }

 public String getDoctor() {
  return doctor;
 }

 public String getVisitDate() {
  return visitDate;
 }

 public MedicalRecord(
   @JsonProperty("recordId") final String recordId,
   @JsonProperty("patientName") final String patientName,
   @JsonProperty("diagnosis") final String diagnosis,
   @JsonProperty("treatment") final String treatment,
   @JsonProperty("doctor") final String doctor,
   @JsonProperty("visitDate") final String visitDate)
 {

  this.recordId = recordId;
  this.patientName = patientName;
  this.diagnosis = diagnosis;
  this.treatment = treatment;
  this.doctor = doctor;
  this.visitDate = visitDate;
 }

 @Override
 public boolean equals(final Object obj) {
  if (this == obj) {
   return true;
  }

  if ((obj == null) || (getClass() != obj.getClass())) {
   return false;
  }

  MedicalRecord other = (MedicalRecord) obj;

  return Objects.deepEquals(
    new String[] { getRecordId(), getPatientName(), getDiagnosis(),
                   getTreatment(), getDoctor(), getVisitDate() },
    new String[] { other.getRecordId(), other.getPatientName(),
                   other.getDiagnosis(), other.getTreatment(),
                   other.getDoctor(), other.getVisitDate() });
 }

 @Override
 public int hashCode() {
  return Objects.hash(getRecordId(), getPatientName(), getDiagnosis(),
                      getTreatment(), getDoctor(), getVisitDate());
 }

 @Override
 public String toString() {
  return this.getClass().getSimpleName() + "@" +
   Integer.toHexString(hashCode()) +
   " [recordId=" + recordId +
   ", patientName=" + patientName +
   ", diagnosis=" + diagnosis +
   ", treatment=" + treatment +
   ", doctor=" + doctor +
   ", visitDate=" + visitDate + "]";
 }
}
