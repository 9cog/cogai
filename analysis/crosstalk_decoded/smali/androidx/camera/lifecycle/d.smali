.class public final synthetic Landroidx/camera/lifecycle/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb0/a;


# instance fields
.field public final synthetic a:Lx/w;


# direct methods
.method public synthetic constructor <init>(Lx/w;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/camera/lifecycle/d;->a:Lx/w;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Lb5/a;
    .locals 1

    iget-object v0, p0, Landroidx/camera/lifecycle/d;->a:Lx/w;

    check-cast p1, Ljava/lang/Void;

    invoke-static {v0, p1}, Landroidx/camera/lifecycle/e;->a(Lx/w;Ljava/lang/Void;)Lb5/a;

    move-result-object p1

    return-object p1
.end method
