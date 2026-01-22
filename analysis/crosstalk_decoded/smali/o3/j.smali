.class final synthetic Lo3/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La3/i;


# instance fields
.field private final synthetic a:Lo3/h;

.field private final synthetic b:Lcom/google/android/gms/location/LocationRequest;


# direct methods
.method synthetic constructor <init>(Lo3/h;Lcom/google/android/gms/location/LocationRequest;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo3/j;->a:Lo3/h;

    iput-object p2, p0, Lo3/j;->b:Lcom/google/android/gms/location/LocationRequest;

    return-void
.end method


# virtual methods
.method public final synthetic accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    check-cast p2, Lw3/m;

    check-cast p1, Lo3/e0;

    sget-object v0, Lo3/i;->l:Lz2/a;

    iget-object v0, p0, Lo3/j;->a:Lo3/h;

    iget-object v1, p0, Lo3/j;->b:Lcom/google/android/gms/location/LocationRequest;

    invoke-virtual {p1, v0, v1, p2}, Lo3/e0;->l0(Lo3/z;Lcom/google/android/gms/location/LocationRequest;Lw3/m;)V

    return-void
.end method
