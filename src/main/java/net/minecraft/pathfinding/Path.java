package net.minecraft.pathfinding;

public class Path
{
    private PathPoint[] pathPoints = new PathPoint[1024];
    private int count;

    public PathPoint addPoint(PathPoint point)
    {
        if (point.index >= 0)
        {
            throw new IllegalStateException("OW KNOWS!");
        }
        else
        {
            if (this.count == this.pathPoints.length)
            {
                PathPoint[] apathpoint = new PathPoint[this.count << 1];
                System.arraycopy(this.pathPoints, 0, apathpoint, 0, this.count);
                this.pathPoints = apathpoint;
            }

            this.pathPoints[this.count] = point;
            point.index = this.count;
            this.sortBack(this.count++);
            return point;
        }
    }

    public void clearPath()
    {
        this.count = 0;
    }

    public PathPoint dequeue()
    {
        PathPoint pathpoint = this.pathPoints[0];
        this.pathPoints[0] = this.pathPoints[--this.count];
        this.pathPoints[this.count] = null;

        if (this.count > 0)
        {
            this.sortForward(0);
        }

        pathpoint.index = -1;
        return pathpoint;
    }

    public void changeDistance(PathPoint pathPoint, float amountF)
    {
        float f = pathPoint.distanceToTarget;
        pathPoint.distanceToTarget = amountF;

        if (amountF < f)
        {
            this.sortBack(pathPoint.index);
        }
        else
        {
            this.sortForward(pathPoint.index);
        }
    }

    private void sortBack(int value)
    {
        PathPoint pathpoint = this.pathPoints[value];
        int i;

        for (float f = pathpoint.distanceToTarget; value > 0; value = i)
        {
            i = value - 1 >> 1;
            PathPoint pathpoint1 = this.pathPoints[i];

            if (f >= pathpoint1.distanceToTarget)
            {
                break;
            }

            this.pathPoints[value] = pathpoint1;
            pathpoint1.index = value;
        }

        this.pathPoints[value] = pathpoint;
        pathpoint.index = value;
    }

    private void sortForward(int value)
    {
        PathPoint pathpoint = this.pathPoints[value];
        float f = pathpoint.distanceToTarget;

        while (true)
        {
            int i = 1 + (value << 1);
            int j = i + 1;

            if (i >= this.count)
            {
                break;
            }

            PathPoint pathpoint1 = this.pathPoints[i];
            float f1 = pathpoint1.distanceToTarget;
            PathPoint pathpoint2;
            float f2;

            if (j >= this.count)
            {
                pathpoint2 = null;
                f2 = Float.POSITIVE_INFINITY;
            }
            else
            {
                pathpoint2 = this.pathPoints[j];
                f2 = pathpoint2.distanceToTarget;
            }

            if (f1 < f2)
            {
                if (f1 >= f)
                {
                    break;
                }

                this.pathPoints[value] = pathpoint1;
                pathpoint1.index = value;
                value = i;
            }
            else
            {
                if (f2 >= f)
                {
                    break;
                }

                this.pathPoints[value] = pathpoint2;
                pathpoint2.index = value;
                value = j;
            }
        }

        this.pathPoints[value] = pathpoint;
        pathpoint.index = value;
    }

    public boolean isPathEmpty()
    {
        return this.count == 0;
    }
}
