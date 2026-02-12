package _EMRManagementSystem;

import org.hyperledger.fabric.contract.Context;
import org.hyperledger.fabric.contract.ContractInterface;
import org.hyperledger.fabric.contract.annotation.Contract;
import org.hyperledger.fabric.contract.annotation.Default;
import org.hyperledger.fabric.contract.annotation.Info;
import org.hyperledger.fabric.contract.annotation.Transaction;
import org.hyperledger.fabric.shim.ChaincodeException;
import org.hyperledger.fabric.shim.ChaincodeStub;
import com.owlike.genson.Genson;

@Contract(
 name = "EMRManagementSystem",
 info = @Info(
  title = "Electronic Medical Records Contract",
  description = "Blockchain based EMR management using Hyperledger Fabric",
  version = "1.0"))
@Default
public final class EMRContract implements ContractInterface {

 private final Genson genson = new Genson();

 private enum EMRErrors {
  RECORD_NOT_FOUND,
  RECORD_ALREADY_EXISTS
 }

 /**
  * Initialize ledger with a sample medical record
  */
 @Transaction()
 public void initLedger(final Context ctx) {

  ChaincodeStub stub = ctx.getStub();

  MedicalRecord record = new MedicalRecord(
    "1",
    "Ravi Kumar",
    "Fever",
    "Paracetamol",
    "Dr. Sharma",
    "2026-02-10");

  String recordState = genson.serialize(record);
  stub.putStringState("1", recordState);
 }

 /**
  * Create new medical record
  */
 @Transaction()
 public MedicalRecord createMedicalRecord(
   final Context ctx,
   final String recordId,
   final String patientName,
   final String diagnosis,
   final String treatment,
   final String doctor,
   final String visitDate) {

  ChaincodeStub stub = ctx.getStub();

  String recordState = stub.getStringState(recordId);

  if (!recordState.isEmpty()) {
   String errorMessage = String.format("Medical record %s already exists", recordId);
   throw new ChaincodeException(errorMessage, EMRErrors.RECORD_ALREADY_EXISTS.toString());
  }

  MedicalRecord record = new MedicalRecord(
    recordId, patientName, diagnosis, treatment, doctor, visitDate);

  recordState = genson.serialize(record);
  stub.putStringState(recordId, recordState);

  return record;
 }

 /**
  * Retrieve medical record by ID
  */
 @Transaction()
 public MedicalRecord getMedicalRecordById(final Context ctx, final String recordId) {

  ChaincodeStub stub = ctx.getStub();
  String recordState = stub.getStringState(recordId);

  if (recordState.isEmpty()) {
   String errorMessage = String.format("Medical record %s does not exist", recordId);
   throw new ChaincodeException(errorMessage, EMRErrors.RECORD_NOT_FOUND.toString());
  }

  MedicalRecord record = genson.deserialize(recordState, MedicalRecord.class);
  return record;
 }

 /**
  * Update treatment or doctor for a record
  */
 @Transaction()
 public MedicalRecord updateMedicalRecord(
   final Context ctx,
   final String recordId,
   final String newDiagnosis,
   final String newTreatment,
   final String newDoctor,
   final String newVisitDate) {

  ChaincodeStub stub = ctx.getStub();
  String recordState = stub.getStringState(recordId);

  if (recordState.isEmpty()) {
   String errorMessage = String.format("Medical record %s does not exist", recordId);
   throw new ChaincodeException(errorMessage, EMRErrors.RECORD_NOT_FOUND.toString());
  }

  MedicalRecord oldRecord = genson.deserialize(recordState, MedicalRecord.class);

  MedicalRecord updatedRecord = new MedicalRecord(
    oldRecord.getRecordId(),
    oldRecord.getPatientName(),
    newDiagnosis,
    newTreatment,
    newDoctor,
    newVisitDate);

  String updatedState = genson.serialize(updatedRecord);
  stub.putStringState(recordId, updatedState);

  return updatedRecord;
 }
}
