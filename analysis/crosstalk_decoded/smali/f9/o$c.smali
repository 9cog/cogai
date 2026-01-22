.class Lf9/o$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly8/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf9/o;->u(Landroid/app/Activity;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ly8/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Ljava/util/List;

.field final synthetic d:Ly8/d;

.field final synthetic e:Lf9/o;


# direct methods
.method constructor <init>(Lf9/o;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ly8/d;)V
    .locals 0

    iput-object p1, p0, Lf9/o$c;->e:Lf9/o;

    iput-object p2, p0, Lf9/o$c;->a:Landroid/content/Context;

    iput-object p3, p0, Lf9/o$c;->b:Ljava/lang/String;

    iput-object p4, p0, Lf9/o$c;->c:Ljava/util/List;

    iput-object p5, p0, Lf9/o$c;->d:Ly8/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 5

    iget-object v0, p0, Lf9/o$c;->e:Lf9/o;

    iget-object v1, p0, Lf9/o$c;->a:Landroid/content/Context;

    iget-object v2, p0, Lf9/o$c;->b:Ljava/lang/String;

    iget-object v3, p0, Lf9/o$c;->c:Ljava/util/List;

    iget-object v4, p0, Lf9/o$c;->d:Ly8/d;

    invoke-static {v0, v1, v2, v3, v4}, Lf9/o;->a(Lf9/o;Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Ly8/d;)V

    return-void
.end method
