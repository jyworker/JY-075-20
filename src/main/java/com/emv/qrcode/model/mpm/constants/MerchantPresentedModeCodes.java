/*
 * Copyright 2019 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.emv.qrcode.model.mpm.constants;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * Constants for Merchant Presented Mode (MPM) QR code field tags.
 * These constants define the EMVCo-assigned tag values for each data field
 * in the Merchant Presented Mode QR code specification.
 *
 * <p>Each constant represents a specific data field that can be present in an MPM QR code.
 * The notation (M), (O), and (C) indicate whether the field is Mandatory, Optional, or Conditional.</p>
 *
 * @see com.emv.qrcode.model.mpm.MerchantPresentedMode
 * @since EMVCo QR Code Specification v1.0
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class MerchantPresentedModeCodes {

  /**
   * (M) Payload Format Indicator - identifies the version of the QR code specification.
   */
  public static final String ID_PAYLOAD_FORMAT_INDICATOR = "00";

  /**
   * Maximum length of Payload Format Indicator value.
   */
  public static final Integer MAX_LENGTH_PAYLOAD_FORMAT_INDICATOR = 2;

  /**
   * (O) Point of Initiation Method - indicates whether the QR code is static or dynamic.
   */
  public static final String ID_POINT_OF_INITIATION_METHOD = "01";

  /**
   * Maximum length of Point of Initiation Method value.
   */
  public static final Integer MAX_LENGTH_POINT_OF_INITIATION_METHOD = 2;

  /**
   * (M) Start of Merchant Account Information reserved range (02-25).
   */
  public static final String ID_MERCHANT_ACCOUNT_INFORMATION_RESERVED_RANGE_START = "02";

  /**
   * (M) End of Merchant Account Information reserved range (02-25).
   */
  public static final String ID_MERCHANT_ACCOUNT_INFORMATION_RESERVED_RANGE_END = "25";

  /**
   * (M) Start of Merchant Account Information reserved additional range (26-51).
   */
  public static final String ID_MERCHANT_ACCOUNT_INFORMATION_RESERVED_ADDITIONAL_RANGE_START = "26";

  /**
   * (M) End of Merchant Account Information reserved additional range (26-51).
   */
  public static final String ID_MERCHANT_ACCOUNT_INFORMATION_RESERVED_ADDITIONAL_RANGE_END = "51";

  /**
   * Maximum length of Merchant Account Information template value.
   */
  public static final Integer MAX_LENGTH_MERCHANT_ACCOUNT_INFORMATION_TEMPLATE = 99;

  /**
   * (M) Merchant Category Code - classifies the type of business.
   */
  public static final String ID_MERCHANT_CATEGORY_CODE = "52";

  /**
   * Maximum length of Merchant Category Code value.
   */
  public static final Integer MAX_LENGTH_MERCHANT_CATEGORY_CODE = 4;

  /**
   * (M) Transaction Currency - ISO 4217 numeric currency code.
   */
  public static final String ID_TRANSACTION_CURRENCY = "53";

  /**
   * Maximum length of Transaction Currency value.
   */
  public static final Integer MAX_LENGTH_TRANSACTION_CURRENCY = 3;

  /**
   * (C) Transaction Amount - the amount of the transaction.
   */
  public static final String ID_TRANSACTION_AMOUNT = "54";

  /**
   * Maximum length of Transaction Amount value.
   */
  public static final Integer MAX_LENGTH_TRANSACTION_AMOUNT = 13;

  /**
   * (O) Tip or Convenience Indicator - indicates if tip or convenience fee applies.
   */
  public static final String ID_TIP_OR_CONVENIENCE_INDICATOR = "55";

  /**
   * Maximum length of Tip or Convenience Indicator value.
   */
  public static final Integer MAX_LENGTH_TIP_OR_CONVENIENCE_INDICATOR = 2;

  /**
   * (C) Value of Convenience Fee Fixed - fixed convenience fee amount.
   */
  public static final String ID_VALUE_OF_CONVENIENCE_FEE_FIXED = "56";

  /**
   * Maximum length of Value of Convenience Fee Fixed value.
   */
  public static final Integer MAX_LENGTH_VALUE_OF_CONVENIENCE_FEE_FIXED = 13;

  /**
   * (C) Value of Convenience Fee Percentage - percentage-based convenience fee.
   */
  public static final String ID_VALUE_OF_CONVENIENCE_FEE_PERCENTAGE = "57";

  /**
   * Maximum length of Value of Convenience Fee Percentage value.
   */
  public static final Integer MAX_LENGTH_VALUE_OF_CONVENIENCE_FEE_PERCENTAGE = 5;

  /**
   * (M) Country Code - ISO 3166-1 numeric country code.
   */
  public static final String ID_COUNTRY_CODE = "58";

  /**
   * Maximum length of Country Code value.
   */
  public static final Integer MAX_LENGTH_COUNTRY_CODE = 2;

  /**
   * (M) Merchant Name - the name of the merchant.
   */
  public static final String ID_MERCHANT_NAME = "59";

  /**
   * Maximum length of Merchant Name value.
   */
  public static final Integer MAX_LENGTH_MERCHANT_NAME = 25;

  /**
   * (M) Merchant City - the city where the merchant is located.
   */
  public static final String ID_MERCHANT_CITY = "60";

  /**
   * Maximum length of Merchant City value.
   */
  public static final Integer MAX_LENGTH_MERCHANT_CITY = 15;

  /**
   * (O) Postal Code - the postal code of the merchant location.
   */
  public static final String ID_POSTAL_CODE = "61";

  /**
   * Maximum length of Postal Code value.
   */
  public static final Integer MAX_LENGTH_POSTAL_CODE = 10;

  /**
   * (O) Additional Data Field Template - contains additional transaction data.
   */
  public static final String ID_ADDITIONAL_DATA_FIELD_TEMPLATE = "62";

  /**
   * Maximum length of Additional Data Field Template value.
   */
  public static final Integer MAX_LENGTH_ADDITIONAL_DATA_FIELD_TEMPLATE = 99;

  /**
   * (M) CRC - Cyclic Redundancy Check value for data integrity.
   */
  public static final String ID_CRC = "63";

  /**
   * Maximum length of CRC value.
   */
  public static final Integer MAX_LENGTH_CRC = 4;

  /**
   * (O) Merchant Information Language Template - language-specific merchant info.
   */
  public static final String ID_MERCHANT_INFORMATION_LANGUAGE_TEMPLATE = "64";

  /**
   * Maximum length of Merchant Information Language Template value.
   */
  public static final Integer MAX_LENGTH_MERCHANT_INFORMATION_LANGUAGE_TEMPLATE = 99;

  /**
   * (O) Start of RFU (Reserved for Future Use) range for EMVCo (65-79).
   */
  public static final String ID_RFU_FOR_EMVCO_RANGE_START = "65";

  /**
   * (O) End of RFU (Reserved for Future Use) range for EMVCo (65-79).
   */
  public static final String ID_RFU_FOR_EMVCO_RANGE_END = "79";

  /**
   * Maximum length of RFU for EMVCo field value.
   */
  public static final Integer MAX_LENGTH_RFU_FOR_EMVCO = 99;

  /**
   * (O) Start of Unreserved Templates range (80-99).
   */
  public static final String ID_UNRESERVED_TEMPLATES_RANGE_START = "80";

  /**
   * (O) End of Unreserved Templates range (80-99).
   */
  public static final String ID_UNRESERVED_TEMPLATES_RANGE_END = "99";

  /**
   * Maximum length of Unreserved Template value.
   */
  public static final Integer MAX_LENGTH_UNRESERVED_TEMPLATE = 99;

  /**
   * Reserved: Alias for Merchant Account Information reserved range start.
   */
  public static final String ID_MERCHANT_ACCOUNT_INFORMATION_RESERVED = ID_MERCHANT_ACCOUNT_INFORMATION_RESERVED_RANGE_START;

  /**
   * Reserved: Alias for Merchant Account Information reserved additional range start.
   */
  public static final String ID_MERCHANT_ACCOUNT_INFORMATION_RESERVED_ADDITIONAL = ID_MERCHANT_ACCOUNT_INFORMATION_RESERVED_ADDITIONAL_RANGE_START;

  /**
   * Reserved: Alias for RFU for EMVCo range start.
   */
  public static final String ID_RFU_FOR_EMVCO = ID_RFU_FOR_EMVCO_RANGE_START;

  /**
   * Reserved: Alias for Unreserved Templates range start.
   */
  public static final String ID_UNRESERVED_TEMPLATES = ID_UNRESERVED_TEMPLATES_RANGE_START;

}
