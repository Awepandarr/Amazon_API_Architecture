package com.ecommercesite.coursework.entities.payment;

public class PaymentComplete {
  private final boolean isSuccess;
  private final String transactionId;
  private final String errorMessage;

  public PaymentComplete(boolean isSuccess, String transactionId, String errorMessage) {
    this.isSuccess = isSuccess;
    this.transactionId = transactionId;
    this.errorMessage = errorMessage;
  }

  public static PaymentComplete success(String transactionId) {
    return new PaymentComplete(true, transactionId, null);
  }

  public static PaymentComplete failure(String errorMessage) {
    return new PaymentComplete(false, null, errorMessage);
  }

  public boolean isSuccess() {
    return isSuccess;
  }

  public String getTransactionId() {
    return transactionId;
  }

  public String getErrorMessage() {
    return errorMessage;
  }
}
