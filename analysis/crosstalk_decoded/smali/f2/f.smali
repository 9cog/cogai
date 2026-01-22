.class public final synthetic Lf2/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw3/h;


# instance fields
.field public final synthetic a:Lf2/c0;


# direct methods
.method public synthetic constructor <init>(Lf2/c0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/f;->a:Lf2/c0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lf2/f;->a:Lf2/c0;

    check-cast p1, Landroid/location/Location;

    invoke-interface {v0, p1}, Lf2/c0;->a(Landroid/location/Location;)V

    return-void
.end method
