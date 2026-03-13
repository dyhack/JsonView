package cy.jsonview.code;

import org.junit.Test;

import static org.junit.Assert.*;

public class JsonLExceptionTest {
    
    @Test
    public void testConstructorWithMessage() {
        JsonLException ex = new JsonLException("测试错误");
        
        assertEquals("测试错误", ex.getMessage());
        assertEquals(-1, ex.getLineNumber());
    }
    
    @Test
    public void testConstructorWithMessageAndLineNumber() {
        JsonLException ex = new JsonLException("测试错误", 10);
        
        assertEquals("行 10: 测试错误", ex.getMessage());
        assertEquals(10, ex.getLineNumber());
    }
    
    @Test
    public void testConstructorWithMessageAndCause() {
        Exception cause = new RuntimeException("原始异常");
        JsonLException ex = new JsonLException("测试错误", cause);
        
        assertEquals("测试错误", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }
    
    @Test
    public void testConstructorWithMessageLineNumberAndCause() {
        Exception cause = new RuntimeException("原始异常");
        JsonLException ex = new JsonLException("测试错误", 5, cause);
        
        assertEquals("行 5: 测试错误", ex.getMessage());
        assertEquals(5, ex.getLineNumber());
        assertEquals(cause, ex.getCause());
    }
}
