package space.earlygrey.shapedrewer.shapes;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.FloatArray;
import space.earlygrey.shapedrewer.JoinType;
import space.earlygrey.shapedrewer.ShapeUtils;

public interface Shape<T extends Shape> {
   void draw();

   T color(Color var1);

   interface Arc<T extends Shape.Arc<T>> extends Shape.Sector<Shape.Arc<T>> {
      Shape.Arc joinType(JoinType var1);

      Shape.Arc lineWidth(float var1);
   }

   interface FilledCircle<T extends Shape.FilledCircle<T>> extends Shape<T> {
      T centre(float var1, float var2);

      T centre(Vector2 var1);

      T radius(float var1);
   }

   interface FilledEllipse<T extends Shape.FilledEllipse<T>> extends Shape<T> {
      T centre(float var1, float var2);

      T centre(Vector2 var1);

      T radiusX(float var1);

      T radiusY(float var1);

      T rotation(float var1);

      T rotate(float var1);
   }

   interface FilledPolygon<T extends Shape.FilledPolygon<T>> extends Shape<T> {
      <V extends Vector2> T vertices(Iterable<V> var1);

      T vertices(FloatArray var1);

      T vertices(float[] var1);

      T addVertex(float var1, float var2);

      T addVertex(Vector2 var1);

      T offset(float var1, float var2);

      T scale(float var1, float var2);
   }

   interface FilledRectangle<T extends Shape.FilledRectangle<T>> extends Shape<T> {
      T position(float var1, float var2);

      T position(Vector2 var1);

      T size(float var1, float var2);

      T rotation(float var1);

      T rotate(float var1);
   }

   interface FilledRegularPolygon<T extends Shape.FilledRegularPolygon<T>> extends Shape<T> {
      T centre(Vector2 var1);

      T radiusX(float var1);

      T radiusY(float var1);

      T radius(float var1);

      T rotation(float var1);

      T rotate(float var1);

      T sides(int var1);
   }

   interface FilledTriangle<T extends Shape.FilledTriangle<T>> extends Shape<T> {
      T a(float var1, float var2);

      T b(float var1, float var2);

      T c(float var1, float var2);

      T a(Vector2 var1);

      T b(Vector2 var1);

      T c(Vector2 var1);
   }

   interface Line<T extends Shape.Line<T>> extends Shape<Shape.Line<T>> {
      Shape.Line from(float var1, float var2);

      Shape.Line to(float var1, float var2);

      Shape.Line from(Vector2 var1);

      Shape.Line to(Vector2 var1);

      Shape.Line joinType(JoinType var1);

      Shape.Line lineWidth(float var1);

      Shape.Line startColor(Color var1);

      Shape.Line endColor(Color var1);

      Shape.Line snap(boolean var1);
   }

   interface OutlinedCircle<T extends Shape.OutlinedCircle<T>> extends Shape.FilledCircle<Shape.OutlinedCircle<T>> {
      Shape.OutlinedCircle joinType(JoinType var1);

      Shape.OutlinedCircle lineWidth(float var1);
   }

   interface OutlinedEllipse<T extends Shape.OutlinedEllipse<T>> extends Shape.FilledEllipse<Shape.OutlinedEllipse<T>> {
      Shape.OutlinedEllipse joinType(JoinType var1);

      Shape.OutlinedEllipse lineWidth(float var1);
   }

   interface OutlinedPolygon<T extends Shape.OutlinedPolygon<T>> extends Shape.FilledPolygon<T> {
      T joinType(JoinType var1);

      T lineWidth(float var1);
   }

   interface OutlinedRectangle<T extends Shape.OutlinedRectangle<T>> extends Shape.FilledRectangle<Shape.OutlinedRectangle<T>> {
      Shape.OutlinedRectangle joinType(JoinType var1);

      Shape.OutlinedRectangle lineWidth(float var1);
   }

   interface OutlinedRegularPolygon<T extends Shape.OutlinedRegularPolygon<T>> extends Shape.FilledRegularPolygon<Shape.OutlinedRegularPolygon<T>> {
      Shape.OutlinedRegularPolygon joinType(JoinType var1);

      Shape.OutlinedRegularPolygon lineWidth(float var1);
   }

   interface OutlinedTriangle<T extends Shape.OutlinedTriangle<T>> extends Shape.FilledTriangle<Shape.OutlinedTriangle<T>> {
      Shape.OutlinedTriangle joinType(JoinType var1);

      Shape.OutlinedTriangle lineWidth(float var1);
   }

   interface PolyLine<T extends Shape.PolyLine<T>> extends Shape.OutlinedPolygon<Shape.PolyLine<T>> {
      Shape.PolyLine lineWidth(ShapeUtils.LineWidthFunction var1);
   }

   interface Sector<T extends Shape.Sector<T>> extends Shape<T> {
      T centre(float var1, float var2);

      T centre(Vector2 var1);

      T radius(float var1);

      T startAngle(float var1);

      T radians(float var1);

      T sides(int var1);
   }
}
