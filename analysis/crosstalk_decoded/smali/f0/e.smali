.class public final synthetic Lf0/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic a:Lf0/f;


# direct methods
.method public synthetic constructor <init>(Lf0/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf0/e;->a:Lf0/f;

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    iget-object v0, p0, Lf0/e;->a:Lf0/f;

    check-cast p1, Landroidx/camera/core/impl/h2$e;

    check-cast p2, Landroidx/camera/core/impl/h2$e;

    invoke-static {v0, p1, p2}, Lf0/f;->a(Lf0/f;Landroidx/camera/core/impl/h2$e;Landroidx/camera/core/impl/h2$e;)I

    move-result p1

    return p1
.end method
