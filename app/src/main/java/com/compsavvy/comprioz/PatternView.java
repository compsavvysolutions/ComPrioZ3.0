package com.compsavvy.comprioz;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/** A nine-node drag pattern; the password remains an accessible alternative. */
final class PatternView extends View {
    interface Listener { void onPattern(String value); }
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final ArrayList<Integer> nodes = new ArrayList<>();
    private final Listener listener;
    private float px, py;
    private boolean dragging;
    PatternView(Context context, Listener listener) {
        super(context); this.listener = listener; setClickable(true);
        setContentDescription("Draw a pattern through at least six dots. Use password instead for an accessible alternative.");
    }
    private float side() { return Math.min(getWidth(), getHeight()); }
    private float x(int n) { return (getWidth()-side())/2 + side()*(0.18f+0.32f*((n-1)%3)); }
    private float y(int n) { return (getHeight()-side())/2 + side()*(0.18f+0.32f*((n-1)/3)); }
    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas); paint.setColor(0xff084bff); paint.setStrokeWidth(side()*0.022f); paint.setStrokeCap(Paint.Cap.ROUND);
        for(int i=1;i<nodes.size();i++) canvas.drawLine(x(nodes.get(i-1)),y(nodes.get(i-1)),x(nodes.get(i)),y(nodes.get(i)),paint);
        if(dragging&&!nodes.isEmpty()) { int n=nodes.get(nodes.size()-1); canvas.drawLine(x(n),y(n),px,py,paint); }
        for(int i=1;i<=9;i++){paint.setColor(nodes.contains(i)?0xff084bff:0xff8294b4); canvas.drawCircle(x(i),y(i),side()*(nodes.contains(i)?0.037f:0.024f),paint);}
    }
    private void hit(float a,float b){
        for(int n=1;n<=9;n++) if(!nodes.contains(n)&&Math.hypot(a-x(n),b-y(n))<side()*0.095){
            if(!nodes.isEmpty()) { int prev=nodes.get(nodes.size()-1); int r1=(prev-1)/3,c1=(prev-1)%3,r2=(n-1)/3,c2=(n-1)%3;
                if((r1+r2)%2==0&&(c1+c2)%2==0){int mid=((r1+r2)/2)*3+(c1+c2)/2+1;if(mid!=prev&&mid!=n&&!nodes.contains(mid))nodes.add(mid);}
            }
            nodes.add(n);break;
        }
    }
    @Override public boolean onTouchEvent(MotionEvent event){
        switch(event.getActionMasked()){
            case MotionEvent.ACTION_DOWN: getParent().requestDisallowInterceptTouchEvent(true);nodes.clear();dragging=true;break;
            case MotionEvent.ACTION_MOVE: if(!dragging)return false;for(int i=0;i<event.getHistorySize();i++)hit(event.getHistoricalX(i),event.getHistoricalY(i));break;
            case MotionEvent.ACTION_UP: if(!dragging)return false;hit(event.getX(),event.getY());dragging=false;getParent().requestDisallowInterceptTouchEvent(false);StringBuilder s=new StringBuilder();for(int n:nodes)s.append(n);nodes.clear();invalidate();performClick();listener.onPattern(s.toString());return true;
            case MotionEvent.ACTION_CANCEL: nodes.clear();dragging=false;getParent().requestDisallowInterceptTouchEvent(false);invalidate();return true;
            default:return true;
        }
        px=event.getX();py=event.getY();hit(px,py);invalidate();return true;
    }
    @Override public boolean performClick(){super.performClick();return true;}
}
