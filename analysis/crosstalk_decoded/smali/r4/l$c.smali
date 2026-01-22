.class final Lr4/l$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr4/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "c"
.end annotation


# instance fields
.field public final a:Lr4/k;

.field public final b:Landroid/graphics/Path;

.field public final c:Landroid/graphics/RectF;

.field public final d:Lr4/l$b;

.field public final e:F


# direct methods
.method constructor <init>(Lr4/k;FLandroid/graphics/RectF;Lr4/l$b;Landroid/graphics/Path;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, Lr4/l$c;->d:Lr4/l$b;

    iput-object p1, p0, Lr4/l$c;->a:Lr4/k;

    iput p2, p0, Lr4/l$c;->e:F

    iput-object p3, p0, Lr4/l$c;->c:Landroid/graphics/RectF;

    iput-object p5, p0, Lr4/l$c;->b:Landroid/graphics/Path;

    return-void
.end method
