import java.awt.Color;

class GouraudShading implements ShadingModel {
    private RelativeFace face;
    private Point3D[] lights;
    private Color[] colors;

    public void setFace(RelativeFace[] faces, int index, Point3D[] lights) {
        face = faces[index];
        this.lights = lights;
        Vector3D[] normals = face.getNormals();
        colors = new Color[normals.length];
        for(int i = 0; i < normals.length; i++) {
            colors[i] = PhongReflection.getColor(normals[i], face, lights);
        }
    }

    public Color getColor(Point3D point) {
        // If there are no normals (sphere), shade per pixel
        if(colors.length == 0) return PhongReflection.getColor(face.getNormal(point), face, lights);

        double[] weights = face.getWeights(point);
        double red = 0, green = 0, blue = 0;
        for(int i = 0; i < colors.length; i++) {
            red += weights[i] * colors[i].getRed();
            green += weights[i] * colors[i].getGreen();
            blue += weights[i] * colors[i].getBlue();
        }
        
        return new Color((int) Math.min(255, red), (int) Math.min(255, green), (int) Math.min(255, blue));
    }
}
