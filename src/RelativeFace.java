import java.awt.Color;

abstract class RelativeFace {
    private Camera camera;
    private Face face;

    public RelativeFace(Camera camera, Face face) {
        this.camera = camera;
        this.face = face;
    }

    public abstract Point3D getIntersection(Vector3D vector);
    public abstract boolean isBetween(Point3D point1, Point3D point2);
    public abstract double getIntersectionAngle(Vector3D vector);
    public abstract boolean is2DPointInside(Point2D point);
    public abstract boolean isBehindCamera();
    public abstract int get2DLeftBound();
    public abstract int get2DRightBound();
    public abstract int get2DHighBound();
    public abstract int get2DLowBound();
    public abstract Vector3D[] getNormals();
    public abstract double[] getWeights(Point3D point);
    public abstract Vector3D getNormal(Point3D point);

    public Point3D getPointOnFace(Point2D screenPoint) {
        Point3D origin = new Point3D(0, 0, 0);
        double i = (screenPoint.x - camera.getWidth() / 2) / camera.getFocalLength();
        double j = -(screenPoint.y - camera.getHeight() / 2) / camera.getFocalLength();
        return getIntersection(new Vector3D(origin, i, j, 1));
    }

    public Color getColor() {
        return face.getColor();
    }

    public Material getMaterial() {
        return face.getMaterial();
    }
}
