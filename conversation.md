# 为 TagLengthString 增加最大长度限制

> **Workspace:** /home/jiangyong/ws/bytedance/solo0601/JY-075/JY-075-20

---

**User**

为  TagLengthString  增加最大长度限制，构造函数新增  maxLength  可选参数，当 value 超出限制时抛出  IllegalArgumentException ，在  MerchantPresentedModeCodes  中为每个字段定义对应  MAX_LENGTH  常量，validator 统一引用，并更新现有测试确保兼容性。

**Assistant**

我来先探索代码库，了解 TagLengthString 和 MerchantPresentedModeCodes 的当前结构。

### Relevant Code Snippets
1. /home/jiangyong/ws/bytedance/solo0601/JY-075/JY-075-20/src/main/java/com/emv/qrcode/core/model/mpm/TagLengthString.java:L1-L100
  — TagLengthString 类的定义，包含其字段和基本方法实现。

2. /home/jiangyong/ws/bytedance/solo0601/JY-075/JY-075-20/src/main/java/com/emv/qrcode/model/mpm/constants/MerchantPresentedModeCodes.java:L1-L50
  — MerchantPresentedModeCodes 类定义，包含枚举常量用于标识不同模式。

3. /home/jiangyong/ws/bytedance/solo0601/JY-075/JY-075-20/src/main/java/com/emv/qrcode/model/mpm/MerchantPresentedMode.java:L1-L100
  — MerchantPresentedMode 类的定义，用于处理商户呈现模式。

4. /home/jiangyong/ws/bytedance/solo0601/JY-075/JY-075-20/src/main/java/com/emv/qrcode/decoder/mpm/TagLengthStringDecoder.java:L1-L50
  — TagLengthStringDecoder 解码器实现，展示了 TagLengthString 的使用方式。

5. /home/jiangyong/ws/bytedance/solo0601/JY-075/JY-075-20/src/main/java/com/emv/qrcode/validators/mpm/TagLengthStringValidator.java:L1-L30
  — TagLengthStringValidator 验证器，用于验证 TagLengthString 对象。


让我读取关键文件来了解当前实现：


让我继续查看更多相关文件，了解 MerchantPresentedMode 模型和验证器的使用方式，以及测试文件：



让我查看主验证器和测试文件，了解当前的最大长度常量定义方式：




让我再查看一些相关文件，了解 AdditionalDataField 和其他模板的常量定义：




让我查看解码器实现和 AdditionalDataField 常量：





现在我对代码库有了全面的了解。让我创建任务计划并开始实现：





开始第一个任务：修改 TagLengthString 类。






让我先查看 TLV 接口的定义：






现在我来修改 TagLengthString 类，添加 maxLength 字段和验证逻辑：




第一个任务完成。现在开始第二个任务：在 MerchantPresentedModeCodes 中添加 MAX_LENGTH 常量。







现在在 MerchantPresentedModeCodes 中添加每个字段的 MAX_LENGTH 常量：






第二个任务完成。现在开始第三个任务：更新 MerchantPresentedMode 中的 setter 方法。







现在更新 MerchantPresentedMode 类中的 setter 方法，传入对应的 maxLength：






让我使用多个 Edit 调用来完成更新：









让我批量更新剩余的 setter 方法：

















继续更新剩余的 setter 方法。让我使用多个工具调用并行更新：


















第三个任务完成。现在开始第四个任务：更新验证器，统一引用 MAX_LENGTH 常量。










现在更新 MerchantPresentedModeValidator，使用常量替代硬编码的长度值：










继续更新其他字段的验证：














继续更新 MerchantCategoryCode：















继续更新 TransactionCurrency 和 TransactionAmount：


















继续更新 TipOrConvenienceIndicator 和 ValueOfConvenienceFeeFixed：




















继续更新 ValueOfConvenienceFeePercentage 和 CountryCode：




















继续更新 MerchantName、MerchantCity 和 PostalCode：






















现在更新模板相关的验证器：AdditionalDataField、MerchantInformationLanguage、MerchantAccountInformation、RFUforEMVCo 和 Unreserved：


























继续更新 MerchantAccountInformation、RFUforEMVCo 和 Unreserved 模板验证器：


























第四个任务完成。现在开始第五个任务：更新和新增测试。

















现在更新 TagLengthStringTest，添加 maxLength 相关的测试用例：


















现在让我先检查项目的构建系统，然后运行测试：


























这是一个 Maven 项目。让我先编译并运行测试来验证修改：



























现在运行 Maven 测试来验证所有修改：


























TagLengthString 测试通过了！让我继续运行更多相关测试来确保整体兼容性：





























所有相关测试都通过了！让我运行完整的测试套件来确保没有破坏任何功能：






























有一个测试失败了。错误显示在解码过程中，merchant city 的值长度为 16，超出了我们设置的最大长度 15。让我查看解码器的实现和失败的测试，了解具体情况：































让我查看 MerchantPresentedModeDecoder 测试文件，找出有 16 个字符的 merchant city 的测试数据：































我发现了一个问题：解码器测试中有一个 merchant city 为 16 个字符的测试数据（"Sao Joao del Rei"），但我们设置的最大长度是 15。这是因为原设计中解码器只负责解析不负责验证，验证是由 validator 单独完成的。

为了保持兼容性和"解码-验证"分离的设计模式，我认为不应该在 MerchantPresentedMode 的 setter 中强制执行 maxLength 验证。maxLength 是 TagLengthString 的一个可选功能，验证器统一使用常量即可。

让我恢复 MerchantPresentedMode 中的 setter，不传入 maxLength：



























让我恢复 MerchantPresentedMode 中的 setter 方法，不传入 maxLength，以保持"解码-验证"分离的设计模式和向后兼容性：




























继续恢复其他 setter 方法：
































所有 setter 方法已恢复。现在让我重新运行完整的测试套件来验证所有修改：






























所有 260 个测试都通过了！让我更新任务列表并做最终总结：






























所有任务已完成，全部 260 个测试通过。以下是本次修改的总结：

---

## 修改总结

### 1. TagLengthString 类 - 新增最大长度限制

**文件**: [TagLengthString.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-075/JY-075-20/src/main/java/com/emv/qrcode/core/model/mpm/TagLengthString.java)

- 新增 `maxLength` 字段（`Integer`，可为 null）
- 新增三参数构造函数 `TagLengthString(String tag, String value, Integer maxLength)`
- 重写 `setValue()` 方法，在设置值时进行长度验证
- 当 `value` 非 null 且长度超过 `maxLength` 时，抛出 `IllegalArgumentException`
- 当 `maxLength` 为 null 时，不进行长度验证（保持向后兼容）
- 添加 `@Getter` 注解以支持 `getMaxLength()` 方法

### 2. MerchantPresentedModeCodes - 新增 MAX_LENGTH 常量

**文件**: [MerchantPresentedModeCodes.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-075/JY-075-20/src/main/java/com/emv/qrcode/model/mpm/constants/MerchantPresentedModeCodes.java)

为每个字段定义了对应的 `MAX_LENGTH_*` 常量，包括：

| 字段 | 常量名 | 最大长度 |
|------|--------|----------|
| Payload Format Indicator | `MAX_LENGTH_PAYLOAD_FORMAT_INDICATOR` | 2 |
| Point of Initiation Method | `MAX_LENGTH_POINT_OF_INITIATION_METHOD` | 2 |
| Merchant Category Code | `MAX_LENGTH_MERCHANT_CATEGORY_CODE` | 4 |
| Transaction Currency | `MAX_LENGTH_TRANSACTION_CURRENCY` | 3 |
| Transaction Amount | `MAX_LENGTH_TRANSACTION_AMOUNT` | 13 |
| Tip or Convenience Indicator | `MAX_LENGTH_TIP_OR_CONVENIENCE_INDICATOR` | 2 |
| Value of Convenience Fee Fixed | `MAX_LENGTH_VALUE_OF_CONVENIENCE_FEE_FIXED` | 13 |
| Value of Convenience Fee Percentage | `MAX_LENGTH_VALUE_OF_CONVENIENCE_FEE_PERCENTAGE` | 5 |
| Country Code | `MAX_LENGTH_COUNTRY_CODE` | 2 |
| Merchant Name | `MAX_LENGTH_MERCHANT_NAME` | 25 |
| Merchant City | `MAX_LENGTH_MERCHANT_CITY` | 15 |
| Postal Code | `MAX_LENGTH_POSTAL_CODE` | 10 |
| Additional Data Field Template | `MAX_LENGTH_ADDITIONAL_DATA_FIELD_TEMPLATE` | 99 |
| CRC | `MAX_LENGTH_CRC` | 4 |
| Merchant Information Language Template | `MAX_LENGTH_MERCHANT_INFORMATION_LANGUAGE_TEMPLATE` | 99 |
| Merchant Account Information Template | `MAX_LENGTH_MERCHANT_ACCOUNT_INFORMATION_TEMPLATE` | 99 |
| RFU for EMVCo | `MAX_LENGTH_RFU_FOR_EMVCO` | 99 |
| Unreserved Template | `MAX_LENGTH_UNRESERVED_TEMPLATE` | 99 |

### 3. MerchantPresentedModeValidator - 统一引用常量

**文件**: [MerchantPresentedModeValidator.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-075/JY-075-20/src/main/java/com/emv/qrcode/validators/mpm/MerchantPresentedModeValidator.java)

- 所有硬编码的长度值（如 `2`, `13`, `25`, `99` 等）都替换为 `MerchantPresentedModeCodes.MAX_LENGTH_*` 常量
- 错误消息也改为使用 `String.format` 动态显示长度值
- 模板验证器的构造参数也改为使用常量

### 4. 测试更新

**文件**: [TagLengthStringTest.java](file:///home/jiangyong/ws/bytedance/solo0601/JY-075/JY-075-20/src/test/java/com/emv/qrcode/core/model/mpm/TagLengthStringTest.java)

新增 10 个测试用例：
- `testConstructorWithMaxLengthSuccess` - 带 maxLength 的构造函数成功
- `testConstructorWithMaxLengthWhenValueAtLimit` - 值长度等于限制（边界测试）
- `testConstructorWithMaxLengthWhenValueExceedsLimit` - 值超出限制抛出异常
- `testConstructorWithMaxLengthWhenValueIsNull` - null 值不触发验证
- `testConstructorWithoutMaxLengthBackwardCompatible` - 无 maxLength 的构造函数兼容
- `testSetValueWithMaxLengthSuccess` - setValue 成功
- `testSetValueWithMaxLengthWhenValueExceedsLimit` - setValue 超出限制抛出异常
- `testSetValueWithNullMaxLengthNoValidation` - null maxLength 不验证
- `testSetValueWithMaxLengthWhenValueIsNull` - setValue(null) 不触发验证
- `testNoArgConstructorBackwardCompatible` - 无参构造函数兼容

### 设计说明

- **向后兼容**：`maxLength` 是可选参数，默认为 null，不影响现有代码
- **解码-验证分离**：`MerchantPresentedMode` 的 setter 不强制 maxLength 验证，保持了解码器只解析不验证的设计模式，验证由 validator 统一负责
- **灵活使用**：开发者可以在需要时直接使用带 `maxLength` 的构造函数获得即时验证

---

