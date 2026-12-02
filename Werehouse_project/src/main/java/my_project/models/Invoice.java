package my_project.models;

import my_project.enums.OperationType;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Invoice {
    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private String invoiceNumber;
    private LocalDateTime dateTime;
    private OperationType type;
    private String operatorUsername;
    private String partnerId;
    private String partnerName;
    private String productId;
    private String getProductName;
    private double quantity;
    private double unitPrice;
    private double totalAmount;

    public Invoice(String invoiceNumber, LocalDateTime dateTime, OperationType type, String operatorUsername,
                   String partnerId, String partnerName, String productId, String getProductName,
                   double quantity, double unitPrice, double totalAmount) {
        this.invoiceNumber = invoiceNumber;
        this.dateTime = dateTime;
        this.type = type;
        this.operatorUsername = operatorUsername;
        this.partnerId = partnerId;
        this.partnerName = partnerName;
        this.productId = productId;
        this.getProductName = getProductName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalAmount = totalAmount;
    }

    public String getInvoiceNumber() {return invoiceNumber;}

    public LocalDateTime getDateTime() {return dateTime;}

    public String getFormattedDate(){return dateTime.format(FORMATTER);}

    public OperationType getType() {return type;}

    public String getOperatorUsername() {return operatorUsername;}

    public String getPartnerId() {return partnerId;}

    public String getPartnerName() {return partnerName;}

    public String getProductId() {return productId;}

    public String getGetProductName() {return getProductName;}

    public double getQuantity() {return quantity;}

    public double getUnitPrice() {return unitPrice;}

    public double getTotalAmount() {return totalAmount;}
}
