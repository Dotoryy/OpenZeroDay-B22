package net.minecraft.client.shader;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.OpenGlHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.util.vector.Matrix4f;

public class ShaderUniform
{
    private static final Logger logger = LogManager.getLogger();
    private int uniformLocation;
    private final int uniformCount;
    private final int uniformType;
    private final IntBuffer uniformIntBuffer;
    private final FloatBuffer uniformFloatBuffer;
    private final String shaderName;
    private boolean dirty;
    private final ShaderManager shaderManager;

    public ShaderUniform(String name, int type, int count, ShaderManager manager)
    {
        this.shaderName = name;
        this.uniformCount = count;
        this.uniformType = type;
        this.shaderManager = manager;

        if (type <= 3)
        {
            this.uniformIntBuffer = BufferUtils.createIntBuffer(count);
            this.uniformFloatBuffer = null;
        }
        else
        {
            this.uniformIntBuffer = null;
            this.uniformFloatBuffer = BufferUtils.createFloatBuffer(count);
        }

        this.uniformLocation = -1;
        this.markDirty();
    }

    private void markDirty()
    {
        this.dirty = true;

        if (this.shaderManager != null)
        {
            this.shaderManager.markDirty();
        }
    }

    public static int parseType(String str)
    {
        int i = -1;

        if (str.equals("int"))
        {
            i = 0;
        }
        else if (str.equals("float"))
        {
            i = 4;
        }
        else if (str.startsWith("matrix"))
        {
            if (str.endsWith("2x2"))
            {
                i = 8;
            }
            else if (str.endsWith("3x3"))
            {
                i = 9;
            }
            else if (str.endsWith("4x4"))
            {
                i = 10;
            }
        }

        return i;
    }

    public void setUniformLocation(int uniformLocation)
    {
        this.uniformLocation = uniformLocation;
    }

    public String getShaderName()
    {
        return this.shaderName;
    }

    public void set(float amountF)
    {
        this.uniformFloatBuffer.position(0);
        this.uniformFloatBuffer.put(0, amountF);
        this.markDirty();
    }

    public void set(float amountF, float amountF2)
    {
        this.uniformFloatBuffer.position(0);
        this.uniformFloatBuffer.put(0, amountF);
        this.uniformFloatBuffer.put(1, amountF2);
        this.markDirty();
    }

    public void set(float amountF, float amountF2, float amountF3)
    {
        this.uniformFloatBuffer.position(0);
        this.uniformFloatBuffer.put(0, amountF);
        this.uniformFloatBuffer.put(1, amountF2);
        this.uniformFloatBuffer.put(2, amountF3);
        this.markDirty();
    }

    public void set(float amountF, float amountF2, float amountF3, float amountF4)
    {
        this.uniformFloatBuffer.position(0);
        this.uniformFloatBuffer.put(amountF);
        this.uniformFloatBuffer.put(amountF2);
        this.uniformFloatBuffer.put(amountF3);
        this.uniformFloatBuffer.put(amountF4);
        this.uniformFloatBuffer.flip();
        this.markDirty();
    }

    public void processFloat(float amountF, float amountF2, float amountF3, float amountF4)
    {
        this.uniformFloatBuffer.position(0);

        if (this.uniformType >= 4)
        {
            this.uniformFloatBuffer.put(0, amountF);
        }

        if (this.uniformType >= 5)
        {
            this.uniformFloatBuffer.put(1, amountF2);
        }

        if (this.uniformType >= 6)
        {
            this.uniformFloatBuffer.put(2, amountF3);
        }

        if (this.uniformType >= 7)
        {
            this.uniformFloatBuffer.put(3, amountF4);
        }

        this.markDirty();
    }

    public void set(int value, int value2, int value3, int value4)
    {
        this.uniformIntBuffer.position(0);

        if (this.uniformType >= 0)
        {
            this.uniformIntBuffer.put(0, value);
        }

        if (this.uniformType >= 1)
        {
            this.uniformIntBuffer.put(1, value2);
        }

        if (this.uniformType >= 2)
        {
            this.uniformIntBuffer.put(2, value3);
        }

        if (this.uniformType >= 3)
        {
            this.uniformIntBuffer.put(3, value4);
        }

        this.markDirty();
    }

    public void set(float[] amountFArray)
    {
        if (amountFArray.length < this.uniformCount)
        {
            logger.warn("Uniform.set called with a too-small value array (expected " + this.uniformCount + ", got " + amountFArray.length + "). Ignoring.");
        }
        else
        {
            this.uniformFloatBuffer.position(0);
            this.uniformFloatBuffer.put(amountFArray);
            this.uniformFloatBuffer.position(0);
            this.markDirty();
        }
    }

    public void set(float amountF, float amountF2, float amountF3, float amountF4, float amountF5, float amountF6, float amountF7, float amountF8, float amountF9, float amountF10, float amountF11, float amountF12, float amountF13, float amountF14, float amountF15, float amountF16)
    {
        this.uniformFloatBuffer.position(0);
        this.uniformFloatBuffer.put(0, amountF);
        this.uniformFloatBuffer.put(1, amountF2);
        this.uniformFloatBuffer.put(2, amountF3);
        this.uniformFloatBuffer.put(3, amountF4);
        this.uniformFloatBuffer.put(4, amountF5);
        this.uniformFloatBuffer.put(5, amountF6);
        this.uniformFloatBuffer.put(6, amountF7);
        this.uniformFloatBuffer.put(7, amountF8);
        this.uniformFloatBuffer.put(8, amountF9);
        this.uniformFloatBuffer.put(9, amountF10);
        this.uniformFloatBuffer.put(10, amountF11);
        this.uniformFloatBuffer.put(11, amountF12);
        this.uniformFloatBuffer.put(12, amountF13);
        this.uniformFloatBuffer.put(13, amountF14);
        this.uniformFloatBuffer.put(14, amountF15);
        this.uniformFloatBuffer.put(15, amountF16);
        this.markDirty();
    }

    public void set(Matrix4f matrix4f)
    {
        this.set(matrix4f.m00, matrix4f.m01, matrix4f.m02, matrix4f.m03, matrix4f.m10, matrix4f.m11, matrix4f.m12, matrix4f.m13, matrix4f.m20, matrix4f.m21, matrix4f.m22, matrix4f.m23, matrix4f.m30, matrix4f.m31, matrix4f.m32, matrix4f.m33);
    }

    public void upload()
    {
        if (!this.dirty)
        {
            ;
        }

        this.dirty = false;

        if (this.uniformType <= 3)
        {
            this.uploadInt();
        }
        else if (this.uniformType <= 7)
        {
            this.uploadFloat();
        }
        else
        {
            if (this.uniformType > 10)
            {
                logger.warn("Uniform.upload called, but type value (" + this.uniformType + ") is not " + "a valid type. Ignoring.");
                return;
            }

            this.uploadFloatMatrix();
        }
    }

    private void uploadInt()
    {
        switch (this.uniformType)
        {
            case 0:
                OpenGlHelper.glUniform1(this.uniformLocation, this.uniformIntBuffer);
                break;

            case 1:
                OpenGlHelper.glUniform2(this.uniformLocation, this.uniformIntBuffer);
                break;

            case 2:
                OpenGlHelper.glUniform3(this.uniformLocation, this.uniformIntBuffer);
                break;

            case 3:
                OpenGlHelper.glUniform4(this.uniformLocation, this.uniformIntBuffer);
                break;

            default:
                logger.warn("Uniform.upload called, but count value (" + this.uniformCount + ") is " + " not in the range of 1 to 4. Ignoring.");
        }
    }

    private void uploadFloat()
    {
        switch (this.uniformType)
        {
            case 4:
                OpenGlHelper.glUniform1(this.uniformLocation, this.uniformFloatBuffer);
                break;

            case 5:
                OpenGlHelper.glUniform2(this.uniformLocation, this.uniformFloatBuffer);
                break;

            case 6:
                OpenGlHelper.glUniform3(this.uniformLocation, this.uniformFloatBuffer);
                break;

            case 7:
                OpenGlHelper.glUniform4(this.uniformLocation, this.uniformFloatBuffer);
                break;

            default:
                logger.warn("Uniform.upload called, but count value (" + this.uniformCount + ") is " + "not in the range of 1 to 4. Ignoring.");
        }
    }

    private void uploadFloatMatrix()
    {
        switch (this.uniformType)
        {
            case 8:
                OpenGlHelper.glUniformMatrix2(this.uniformLocation, true, this.uniformFloatBuffer);
                break;

            case 9:
                OpenGlHelper.glUniformMatrix3(this.uniformLocation, true, this.uniformFloatBuffer);
                break;

            case 10:
                OpenGlHelper.glUniformMatrix4(this.uniformLocation, true, this.uniformFloatBuffer);
        }
    }
}
