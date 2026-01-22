.class public final synthetic Lp9/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnDragListener;


# instance fields
.field public final synthetic a:Lp9/b;


# direct methods
.method public synthetic constructor <init>(Lp9/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp9/a;->a:Lp9/b;

    return-void
.end method


# virtual methods
.method public final onDrag(Landroid/view/View;Landroid/view/DragEvent;)Z
    .locals 1

    iget-object v0, p0, Lp9/a;->a:Lp9/b;

    invoke-static {v0, p1, p2}, Lp9/b;->a(Lp9/b;Landroid/view/View;Landroid/view/DragEvent;)Z

    move-result p1

    return p1
.end method
