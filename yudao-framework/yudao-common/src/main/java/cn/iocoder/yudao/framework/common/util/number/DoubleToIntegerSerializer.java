package cn.iocoder.yudao.framework.common.util.number;


import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;

/**
 * @author xiehuigang
 * @description: TODO
 * @date 2025/7/17 20:02
 */
public class DoubleToIntegerSerializer extends JsonSerializer<Double> {
    @Override
    public void serialize(Double value, JsonGenerator gen, SerializerProvider provider) throws IOException {
        gen.writeNumber(value != null ? value.longValue() : null);
    }
}
