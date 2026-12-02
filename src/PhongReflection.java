import java.awt.Color;

class PhongReflection {
    static double ka = 0.2;
    static double kd = 0.6;

    public static Color getColor(Vector3D normal, RelativeFace face, Point3D[] lights) {
        Point3D point = normal.getOrigin();
        Material material = face.getMaterial();
        Vector3D n = normal.getUnitVector();
        Vector3D v = new Vector3D(point, -point.x, -point.y, -point.z).getUnitVector();

        double matte = ka;
        double highlight = 0;
        for(int i = 0; i < lights.length; i++) {
            Vector3D l = new Vector3D(point, lights[i].x - point.x, lights[i].y - point.y, lights[i].z - point.z).getUnitVector();
            double ln = l.getDotProduct(n);
            if(ln <= 0) continue;
            Vector3D r = new Vector3D(point, 2 * ln * n.getI() - l.getI(), 2 * ln * n.getJ() - l.getJ(), 2 * ln * n.getK() - l.getK());
            matte += kd * ln;
            highlight += material.ks() * Math.pow(Math.max(v.getDotProduct(r), 0), material.alpha());
        }

        Color color = face.getColor();
        int red = (int) Math.min(255, color.getRed() * matte + 255 * highlight);
        int green = (int) Math.min(255, color.getGreen() * matte + 255 * highlight);
        int blue = (int) Math.min(255, color.getBlue() * matte + 255 * highlight);
        return new Color(red, green, blue);
    }
}
